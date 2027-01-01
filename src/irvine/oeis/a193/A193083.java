package irvine.oeis.a193;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A193083 Decimal expansion of the constant term of the reduction of (e^x)*cos(x) by x^2-&gt;x+1.
 * @author Gregory Morse
 */
public class A193083 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A193083() {
    super(0, CR.PHI.exp().multiply(CR.PHI.cos()).multiply(CR.PHI.subtract(1))
      .add(CR.ONE.subtract(CR.PHI).exp().multiply(CR.ONE.subtract(CR.PHI).cos()).multiply(CR.PHI)).divide(CR.FIVE.sqrt()));
  }
}
