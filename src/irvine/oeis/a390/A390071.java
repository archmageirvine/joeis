package irvine.oeis.a390;

import irvine.math.cr.CR;
import irvine.oeis.a006.A006752;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A390071 Decimal expansion of Sum_{k&gt;=1} (zeta(2*k)-1) / (16^k * k * (2*k+1)).
 * @author Gregory Morse
 */
public class A390071 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A390071() {
    super(0, CR.valueOf(-3)
      .add(new A006752().getCR().multiply(2).divide(CR.PI))
      .add(CR.FIVE.pow(5).multiply(CR.PI).divide(CR.TWO.pow(5).multiply(CR.THREE.pow(3))).log()));
  }
}
