package irvine.oeis.a399;

import java.util.List;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A399855 a(n) is the least k &gt; 1 such that the factorial base expansion of n appears as a substring in that of k*n.
 * @author Gregory Morse
 */
public class A399855 extends LambdaSequence {

  /** Construct the sequence. */
  public A399855() {
    super(0, A399855::multiple);
  }

  private static Z multiple(final long n) {
    final List<Z> word = ZUtils.factorialBaseList(Z.valueOf(n));
    long k = 2;
    while (!FactorialDigitArithmetic.contains(Z.valueOf(k).multiply(n), word)) {
      ++k;
    }
    return Z.valueOf(k);
  }
}
