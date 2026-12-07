package irvine.oeis.a328;

import irvine.math.function.PrimorialBase;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328620 Number of nonleading zeros in primorial base expansion of n, a(0) = 0 by convention.
 * @author Gregory Morse
 */
public class A328620 extends LambdaSequence {

  /** Construct the sequence. */
  public A328620() {
    super(0, A328620::compute);
  }

  private static Z compute(final long n) {
    if (n == 0) {
      return Z.ZERO;
    }
    long count = 0;
    for (final Z d : PrimorialBase.primorialBaseList(Z.valueOf(n))) {
      if (d.isZero()) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
