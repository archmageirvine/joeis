package irvine.oeis.a184;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A184328 Primes whose digital product is a positive square.
 * @author Gregory Morse
 */
public class A184328 extends FilterSequence {

  /** Construct the sequence. */
  public A184328() {
    super(1, new A000040(), p -> {
      final Z q = Functions.DIGIT_PRODUCT.z(10, p);
      return !q.isZero() && q.isSquare();
    });
  }
}
