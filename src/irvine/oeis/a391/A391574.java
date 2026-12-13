package irvine.oeis.a391;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A391574 Numbers k such that 3*k = A048720(3,m) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391574 extends FilterSequence {

  /** Construct the sequence. */
  public A391574() {
    this(false);
  }

  /**
   * Choose whether to require a strictly larger quotient.
   * @param greater whether the quotient must be greater than k
   */
  protected A391574(final boolean greater) {
    super(1, new A000027(), k -> {
      final Z[] qr = BinaryPolynomial.divideAndRemainder(k.multiply(3), Z.THREE);
      return qr[1].isZero() && (!greater || qr[0].compareTo(k) > 0);
    });
  }
}
