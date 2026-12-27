package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A344318 Number of partitions of n into consecutive parts not divisible by 3.
 * @author Gregory Morse
 */
public class A344318 extends Sequence1 {

  private final int mModulus;
  private long mN = 0;

  /** Construct the sequence. */
  public A344318() {
    this(3);
  }

  /**
   * Omit the multiples of the modulus from the alphabet of parts.
   * @param modulus excluded divisor
   */
  protected A344318(final int modulus) {
    mModulus = modulus;
  }

  private long advance(final long x) {
    return (x + 1) % mModulus == 0 ? x + 2 : x + 1;
  }

  @Override
  public Z next() {
    ++mN;
    long count = 0;
    long hi = 1;
    long sum = 1;
    for (long lo = 1; lo <= mN; lo = advance(lo)) {
      while (sum < mN) {
        hi = advance(hi);
        sum += hi;
      }
      if (sum == mN) {
        ++count;
      }
      sum -= lo;
    }
    return Z.valueOf(count);
  }
}
