package irvine.oeis.gf;

/**
 * An exponential generating function read from a specified degree at a fixed stride.
 * @author Gregory Morse
 */
public class ShiftedEgfSequence extends EgfSequence {

  private final long mShift;

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param first degree corresponding to that index
   * @param step degree increment
   * @param gf exponential generating function
   */
  protected ShiftedEgfSequence(final int offset, final long first, final long step, final String gf) {
    super(offset, step, gf);
    mShift = Math.subtractExact(first, Math.multiplyExact(step, offset));
  }

  @Override
  protected long coefficientIndex(final long n) {
    return Math.addExact(super.coefficientIndex(n), mShift);
  }
}
