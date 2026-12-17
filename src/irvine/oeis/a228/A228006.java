package irvine.oeis.a228;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A228006 Smallest composite numbers with multiplicative digital root value 0 &lt;= n &lt;= 9.
 * @author Georg Fischer
 */
public class A228006 extends FiniteSequence {

  /** Construct the sequence. */
  public A228006() {
    super(0, FINITE, new Z[0]);
    final Fast prime = new Fast();
    for (int n = 0; n <= 9; ++n) {
      long k = 2;
      while (prime.isPrime(k) || Functions.DIGIT_PRODUCT_ROOT.i(k) != n) {
        ++k;
      }
      add(Z.valueOf(k));
    }
  }
}
