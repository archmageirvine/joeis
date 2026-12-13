package irvine.oeis.a391;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A391576 Numbers k such that A048720(3,k) = 3*m for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391576 extends FilterSequence {

  /** Construct the sequence. */
  public A391576() {
    this(false);
  }

  /**
   * Choose whether to require a strictly smaller quotient.
   * @param smaller whether the quotient must be smaller than k
   */
  protected A391576(final boolean smaller) {
    super(1, new A000027(), k -> {
      final Z prod = BinaryPolynomial.multiply(Z.THREE, k);
      return prod.mod(3) == 0 && (!smaller || prod.compareTo(k.multiply(3)) < 0);
    });
  }
}
