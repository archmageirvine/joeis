package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.base.BinaryTripleCounts;

/**
 * A303430 Number of binary words of length n with exactly twice as many occurrences of subword 101 as occurrences of subword 010.
 * @author Gregory Morse
 */
public class A303430 extends Sequence0 {

  private final BinaryTripleCounts mCounts;
  private int mN = -1;

  /**
   * Construct a sequence with the given ratio.
   * @param ratio number of 101 occurrences per 010
   */
  protected A303430(final int ratio) {
    mCounts = new BinaryTripleCounts(ratio);
  }

  /** Construct the sequence. */
  public A303430() {
    this(2);
  }

  @Override
  public Z next() {
    return mCounts.count(++mN, 0);
  }
}
