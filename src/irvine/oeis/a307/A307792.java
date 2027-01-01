package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A307792 Triangular numbers t(n) such that n / (product of decimal digits of t(n)) is an integer.
 * @author Gregory Morse
 */
public class A307792 extends FilterSequence {

  /** Construct the sequence. */
  public A307792() {
    super(1, new A000217(), (k, n) -> {
      final Z d = Functions.DIGIT_PRODUCT.z(n);
      return !d.isZero() && Z.valueOf(k).mod(d).isZero();
    });
  }
}
