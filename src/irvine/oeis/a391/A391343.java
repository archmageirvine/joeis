package irvine.oeis.a391;

import irvine.factor.factor.Jaguar;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;
import irvine.oeis.a065.A065621;

/**
 * A391343 Odd semiprimes k = p*q such that either k = A048720(A065621(p),x) or k = A048720(A065621(q),x) for some x.
 * @author Gregory Morse
 */
public class A391343 extends FilterSequence {

  private static final A065621 MULTIPLIERS = new A065621();

  private static boolean matches(final Z n) {
    for (final Z p : Jaguar.factor(n).toZArray()) {
      if (BinaryPolynomial.divideAndRemainder(n, MULTIPLIERS.a(p))[1].isZero()) {
        return true;
      }
    }
    return false;
  }

  /**
   * Select odd semiprimes by the polynomial divisibility condition.
   * @param accepts whether divisibility is required or excluded
   */
  protected A391343(final boolean accepts) {
    super(1, new A001358(), n -> n.isOdd() && matches(n) == accepts);
  }

  /** Construct the sequence. */
  public A391343() {
    this(true);
  }
}
