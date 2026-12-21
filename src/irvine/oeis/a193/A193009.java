package irvine.oeis.a193;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A193009 Decimal expansion of the constant term of the reduction of 2^(-x) by x^2-&gt;x+1.
 * @author Gregory Morse
 */
public class A193009 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A193009() {
    super(1, CR.FOUR.pow(CR.PHI
        .subtract(1)).multiply(CR.FIVE
        .add(CR.FIVE.sqrt().multiply(3)))
      .add(CR.FIVE.sqrt()).divide(CR.PHI.multiply(5).multiply(CR.TWO.pow(CR.PHI))));
  }
}
