package irvine.oeis.a178;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A178339 Primes p such that the sum of decimal digits of p divides the product of decimal digits of p+1 and that product is nonzero.
 * @author Gregory Morse
 */
public class A178339 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A178339() {
    super(1, p -> {
      final Z product = Functions.DIGIT_PRODUCT.z(p.add(1));
      return !product.isZero() && product.mod(Functions.DIGIT_SUM.l(p)) == 0;
    });
  }
}
