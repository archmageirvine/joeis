package irvine.oeis.ca;

import irvine.math.z.Z;

/**
 * Counts cells differing from an alternating uniform background in a five-neighbor automaton.
 * @author Gregory Morse
 */
public class AlternatingBackgroundFiveNeighbor2DAutomaton extends FiveNeighbor2DAutomaton {

  private static final int ALL_RULE_BITS = (1 << 10) - 1;
  private final int mEvenRule;
  private final int mOddRule;
  private final boolean mEvenOnly;

  /**
   * Construct the automaton from a single ON seed in an OFF background.
   * @param offset first sequence index
   * @param rule outer totalistic rule; an all-OFF neighborhood must become ON and vice versa
   * @param evenOnly true to count only the even generations
   */
  public AlternatingBackgroundFiveNeighbor2DAutomaton(final int offset, final int rule, final boolean evenOnly) {
    super(offset, rule);
    if (rule < 0 || rule > ALL_RULE_BITS || (rule & 1) == 0 || (rule & (1 << 9)) != 0) {
      throw new IllegalArgumentException("Expected an alternating background");
    }
    mEvenOnly = evenOnly;
    mEvenRule = rule ^ ALL_RULE_BITS;
    mOddRule = Integer.reverse(rule) >>> (Integer.SIZE - 10);
  }

  @Override
  public void computeNext() {
    // At an even generation invert the output. At an odd generation
    // invert the inputs, replacing rule index i by 9 - i.
    mRule = (mGen & 1) == 0 ? mEvenRule : mOddRule;
    super.computeNext();
  }

  @Override
  public Z next() {
    final Z res = nextOn();
    if (mEvenOnly) {
      computeNext();
    }
    return res;
  }
}
