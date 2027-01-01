package irvine.oeis.a228;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A228139 Primes such that the product of their digits subtracted from the prime number is another prime.
 * @author Gregory Morse
 */
public class A228139 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A228139() {
    super(1, p -> {
      final Z d = Functions.DIGIT_PRODUCT.z(p);
      return !d.isZero() && p.subtract(d).isProbablePrime();
    });
  }
}
