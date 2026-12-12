package irvine.oeis;

/**
 * Counts zero-sum words with nonzero differences of specified small orders.
 * @author Gregory Morse
 */
public class NonzeroDifferenceWords extends ZeroSumWordTriangle {

  /** Orders of the differences that must be nonzero. */
  public enum Rule {
    /** Second differences. */
    SECOND(2, false),
    /** First and second differences. */
    FIRST_SECOND(2, true),
    /** Second and third differences. */
    SECOND_THIRD(3, false);

    private final int mOrder;
    private final boolean mFirst;

    Rule(final int order, final boolean first) {
      mOrder = order;
      mFirst = first;
    }
  }

  private final Rule mRule;

  /**
   * Construct the array of word counts, read by antidiagonals.
   * @param rule orders of the required nonzero differences
   */
  public NonzeroDifferenceWords(final Rule rule) {
    super(rule.mOrder, rule.mOrder);
    mRule = rule;
  }

  @Override
  protected boolean reject(final int bound, final int length, final int previous, final int last, final int digit) {
    return mRule.mFirst && length > 0 && last == digit
      || mRule == Rule.SECOND_THIRD && length >= 2 && digit == 2 * last - previous;
  }

  @Override
  protected int forbiddenPredecessor(final int bound, final int previous, final int last, final int digit) {
    return mRule.mOrder == 2 ? 2 * last - digit : digit - 3 * last + 3 * previous;
  }
}
