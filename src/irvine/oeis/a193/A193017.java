package irvine.oeis.a193;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A193017 Decimal expansion of the constant term of the reduction of cosh(x) by x^2-&gt;x+1.
 * @author Gregory Morse
 */
public class A193017 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A193017() {
    super(1, CR.PHI.cosh().multiply(2)
      .add(CR.THREE
        .add(CR.FIVE.sqrt()).multiply(CR.PHI.inverse().cosh())).divide(CR.FIVE
        .add(CR.FIVE.sqrt())));
  }
}
