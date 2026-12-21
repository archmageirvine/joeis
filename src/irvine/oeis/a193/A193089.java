package irvine.oeis.a193;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A193089 Decimal expansion of the constant term of the reduction of (sin(x))^2 by x^2-&gt;x+1.
 * @author Gregory Morse
 */
public class A193089 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A193089() {
    super(0, CR.ONE
      .add(CR.PHI.square().multiply(2).multiply(CR.PHI
          .subtract(1).sin().square()))
      .subtract(CR.PHI.multiply(2).cos()).divide(CR.FIVE
        .add(CR.FIVE.sqrt())));
  }
}
