package ex3;

public class Expression {

	private final Expression delegate;

	protected Expression() {
		this.delegate = null;
	}

	public Expression(int constant) {
		this.delegate = new ConstantExpression(constant);
	}

	public Expression(char op, Expression left, Expression right) {
		this.delegate = createBinaryExpression(op, left, right);
	}

	public int evaluate() {
		return delegate.evaluate();
	}

	private static Expression createBinaryExpression(char op, Expression left, Expression right) {
		switch (op) {
			case '+':
				return new AdditionExpression(left, right);
			case '-':
				return new SubtractionExpression(left, right);
			case '*':
				return new MultiplicationExpression(left, right);
			case '/':
				return new DivisionExpression(left, right);
			default:
				return new InvalidExpression();
		}
	}

	private static final class ConstantExpression extends Expression {
		private final int value;

		private ConstantExpression(int value) {
			this.value = value;
		}

		@Override
		public int evaluate() {
			return value;
		}
	}

	private abstract static class BinaryExpression extends Expression {
		protected final Expression left;
		protected final Expression right;

		protected BinaryExpression(Expression left, Expression right) {
			this.left = left;
			this.right = right;
		}
	}

	private static final class AdditionExpression extends BinaryExpression {
		private AdditionExpression(Expression left, Expression right) {
			super(left, right);
		}

		@Override
		public int evaluate() {
			return left.evaluate() + right.evaluate();
		}
	}

	private static final class SubtractionExpression extends BinaryExpression {
		private SubtractionExpression(Expression left, Expression right) {
			super(left, right);
		}

		@Override
		public int evaluate() {
			return left.evaluate() - right.evaluate();
		}
	}

	private static final class MultiplicationExpression extends BinaryExpression {
		private MultiplicationExpression(Expression left, Expression right) {
			super(left, right);
		}

		@Override
		public int evaluate() {
			return left.evaluate() * right.evaluate();
		}
	}

	private static final class DivisionExpression extends BinaryExpression {
		private DivisionExpression(Expression left, Expression right) {
			super(left, right);
		}

		@Override
		public int evaluate() {
			return left.evaluate() / right.evaluate();
		}
	}

	private static final class InvalidExpression extends Expression {
		@Override
		public int evaluate() {
			throw new IllegalStateException();
		}
	}
}