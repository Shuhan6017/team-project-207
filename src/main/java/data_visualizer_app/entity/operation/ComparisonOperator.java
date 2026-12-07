package data_visualizer_app.entity.operation;

import data_visualizer_app.entity.InvalidOperationException;

/** A comparison used by the threshold filter, such as {@code >} or {@code ==}. */
public enum ComparisonOperator {
  GREATER_THAN(">") {
    @Override
    public boolean test(double left, double right) {
      return left > right;
    }
  },
  GREATER_THAN_OR_EQUAL(">=") {
    @Override
    public boolean test(double left, double right) {
      return left >= right;
    }
  },
  LESS_THAN("<") {
    @Override
    public boolean test(double left, double right) {
      return left < right;
    }
  },
  LESS_THAN_OR_EQUAL("<=") {
    @Override
    public boolean test(double left, double right) {
      return left <= right;
    }
  },
  EQUAL("==") {
    @Override
    public boolean test(double left, double right) {
      return left == right;
    }
  },
  NOT_EQUAL("!=") {
    @Override
    public boolean test(double left, double right) {
      return left != right;
    }
  };

  private final String symbol;

  ComparisonOperator(String symbol) {
    this.symbol = symbol;
  }

  public String getSymbol() {
    return symbol;
  }

  /** Returns whether the left value compares to the right value with this operator. */
  public abstract boolean test(double left, double right);

  /**
   * Returns the operator with the given symbol, such as {@code >=}.
   *
   * @throws InvalidOperationException if no operator has the given symbol
   */
  public static ComparisonOperator fromSymbol(String symbol) {
    for (ComparisonOperator operator : values()) {
      if (operator.symbol.equals(symbol)) {
        return operator;
      }
    }
    throw new InvalidOperationException("Unknown comparison operator: " + symbol);
  }
}
