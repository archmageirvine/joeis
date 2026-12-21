package irvine.oeis.a209;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a135.PrimeCompositeRanks;

/**
 * A209636 Matula-numbers computed for rooted trees encoded by A071162/A071163.
 * @author Gregory Morse
 */
public class A209636 extends LambdaSequence {

  static Z matula(final long n) {
    long m = n == 0 ? 1 : 2;
    for (long k = n; k > 1; k >>>= 1) {
      m = (k & 1) == 0 ? Math.multiplyExact(m, 2) : PrimeCompositeRanks.prime(m);
    }
    return Z.valueOf(m);
  }

  /** Construct the sequence. */
  public A209636() {
    super(0, A209636::matula);
  }
}
