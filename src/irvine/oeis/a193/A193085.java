package irvine.oeis.a193;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A193085 Decimal expansion of the constant term of the reduction of (e^x)*sin(x) by x^2-&gt;x+1.
 * @author Gregory Morse
 */
public class A193085 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A193085() {
    super(1, CR.PHI.exp().multiply(CR.PHI.sin()).multiply(CR.PHI.subtract(1))
      .add(CR.ONE.subtract(CR.PHI).exp().multiply(CR.ONE.subtract(CR.PHI).sin()).multiply(CR.PHI)).divide(CR.FIVE.sqrt()));
  }
}
