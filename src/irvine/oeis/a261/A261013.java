package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.PrimePartitionMultiplicity;

/**
 * A261013 Irregular triangle read by rows: T(n,k) = number of partitions of n into prime parts in which the largest part is the k-th prime.
 * @author Gregory Morse
 */
public class A261013 extends PrimePartitionMultiplicity {

  private int mN = 0;
  private int mK = 0;

  /** Construct the sequence. */
  public A261013() {
    super(false, false);
  }

  @Override
  public Z next() {
    if (mK == Functions.PRIME_PI.i(mN)) {
      ++mN;
      mK = 0;
    }
    if (mN == 1) {
      return Z.ZERO;
    }
    final int p = Functions.PRIME.i(++mK);
    return get(mN - p, p);
  }
}
