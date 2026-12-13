package irvine.oeis.a214;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A214685 a(n) is obtained from n by removing 2s, 3s, and 5s from the prime factorization of n that do not contribute to a factor of 30.
 * @author Gregory Morse
 */
public class A214685 extends LambdaSequence {

  private static Z remove(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final int a = fs.getExponent(Z.TWO);
    final int b = fs.getExponent(Z.THREE);
    final int c = fs.getExponent(Z.FIVE);
    final int min = Math.min(a, Math.min(b, c));
    return Z.valueOf(n).divide(Z.TWO.pow(a - min)).divide(Z.THREE.pow(b - min)).divide(Z.FIVE.pow(c - min));
  }

  /** Construct the sequence. */
  public A214685() {
    super(1, A214685::remove);
  }
}
