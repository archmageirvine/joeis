package irvine.oeis.a300;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a019.A019565;

/**
 * A300834 a(n) = Product_{d|n, d&lt;n} A019565(A003714(d)), where A003714(n) is the n-th Fibbinary number.
 * @author Gregory Morse
 */
public class A300834 extends LambdaSequence {

  private static final A019565 A019565 = new A019565();

  /** Construct the sequence. */
  public A300834() {
    super(1, n -> {
      Z product = Z.ONE;
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (d.compareTo(n) < 0) {
          product = product.multiply(A019565.a(Zeckendorf.encode(d)));
        }
      }
      return product;
    });
  }
}
