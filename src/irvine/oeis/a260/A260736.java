package irvine.oeis.a260;

import java.util.List;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;

/**
 * A260736 a(0) = 0; for n &gt;= 1, a(n) = A000035(n) + a(A257684(n)); in the factorial representation of n the number of digits with maximal possible value allowed in its location.
 * @author Gregory Morse
 */
public class A260736 extends LambdaSequence {

  /** Construct the sequence. */
  public A260736() {
    super(0, n -> entry(n));
  }

  private static Z entry(final long n) {

    final List<Z> d = ZUtils.factorialBaseList(Z.valueOf(n));
    long count = 0;
    for (int k = 0; k < d.size(); ++k) {
      if (d.get(k).intValueExact() == d.size() - k) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
