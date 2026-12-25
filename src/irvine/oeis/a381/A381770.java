package irvine.oeis.a381;

import java.util.List;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;

/**
 * A381770 a(n) is the least k &gt; 0 such that the factorial base expansion of k*n has digits in nonincreasing order.
 * @author Gregory Morse
 */
public class A381770 extends LambdaSequence {

  /** Construct the sequence. */
  public A381770() {
    super(0, n -> find(n));
  }

  private static Z find(final long n) {
    if (n == 0) {
      return Z.ONE;
    }
    Z m = Z.valueOf(n);
    for (long k = 1; ; ++k, m = m.add(n)) {
      if (sorted(m)) {
        return Z.valueOf(k);
      }
    }
  }

  private static boolean sorted(final Z n) {
    final List<Z> d = ZUtils.factorialBaseList(n);
    for (int k = 1; k < d.size(); ++k) {
      if (d.get(k - 1).compareTo(d.get(k)) < 0) {
        return false;
      }
    }
    return true;
  }
}
