package irvine.oeis.a099;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.base.DigitSetMinimum;

/**
 * A099651 For each of the C(10,2) = 45 pairs of decimal digits, record the smallest prime containing only these digits (if one exists); sort.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A099651 extends FiniteSequence {

  private static TreeSet<Z> terms() {
    final Fast primes = new Fast();
    final TreeSet<Z> res = new TreeSet<>();
    for (int a = 0; a < 9; ++a) {
      for (int b = a + 1; b < 10; ++b) {
        // A common factor would divide every candidate. A prime
        // also needs at least one permissible units digit.
        if (Functions.GCD.l(a, b) == 1 && (Functions.GCD.l(a, 10) == 1 || Functions.GCD.l(b, 10) == 1)) {
          res.add(Z.valueOf(DigitSetMinimum.least((1 << a) | (1 << b), true, primes::isPrime)));
        }
      }
    }
    return res;
  }

  /** Construct the sequence. */
  public A099651() {
    super(1, FINITE, terms());
  }
}
