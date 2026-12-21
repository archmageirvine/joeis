package irvine.oeis.a401;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A401346 Decimal expansion of (Pi^5/32)*Product_{j=1..4} csc(Pi*exp(j*i*Pi/5)/2), where i = sqrt(-1).
 * @author Gregory Morse
 */
public class A401346 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A401346() {
    super(1, CR.PI.pow(5).divide(CR.PHI.multiply(CR.PI).divide(2).cos()
        .subtract(CR.FIVE.pow(CR.ONE.divide(4)).multiply(CR.PI).divide(CR.PHI.sqrt().multiply(2)).cosh()).multiply(8).multiply(CR.PHI.multiply(CR.PI).divide(2).sin()
          .subtract(CR.FIVE.pow(CR.ONE.divide(4)).multiply(CR.PI).multiply(CR.PHI.sqrt()).divide(2).cosh()))));
  }
}
