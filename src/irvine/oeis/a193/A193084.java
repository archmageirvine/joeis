package irvine.oeis.a193;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A193084 Decimal expansion of the coefficient of x in the reduction of (e^x)*cos(x) by x^2-&gt;x+1.
 * @author Gregory Morse
 */
public class A193084 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A193084() {
    super(0, CR.PHI.exp().multiply(CR.PHI.cos()).subtract(CR.ONE.subtract(CR.PHI).exp().multiply(CR.ONE.subtract(CR.PHI).cos())).divide(CR.FIVE.sqrt()).abs());
  }
}
