package irvine.oeis.a096;

import irvine.math.cr.CR;
import irvine.math.polynomial.Polynomial;
import irvine.oeis.cons.PolynomialRootExpansionSequence;

/**
 * A096050 Decimal expansion of lim_{n-&gt;oo} B(2n,7)/(B(2n)*49^n) (see comment for B(n,k) definition).
 * @author Gregory Morse
 */
public class A096050 extends PolynomialRootExpansionSequence {

  /** Construct the sequence. */
  public A096050() {
    super(1, Polynomial.create(-2911, 7368, -6192, 1728), CR.valueOf(1.0625), CR.valueOf(1.09375));
  }
}
