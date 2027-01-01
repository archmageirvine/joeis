package irvine.oeis.a193;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A193086 Decimal expansion of the coefficient of x in the reduction of (e^x)*sin(x) by x^2-&gt;x+1.
 * @author Gregory Morse
 */
public class A193086 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A193086() {
    super(1, CR.PHI.exp().multiply(CR.PHI.sin()).subtract(CR.ONE.subtract(CR.PHI).exp().multiply(CR.ONE.subtract(CR.PHI).sin())).divide(CR.FIVE.sqrt()));
  }
}
