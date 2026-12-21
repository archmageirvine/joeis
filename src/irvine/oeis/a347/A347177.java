package irvine.oeis.a347;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A347177 Decimal expansion of real part of (i + (i + (i + (i + ...)^(1/3))^(1/3))^(1/3))^(1/3), where i is the imaginary unit.
 * @author Gregory Morse
 */
public class A347177 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A347177() {
    super(1, CR.ONE.divide(12).multiply(CR.TWO.pow(CR.TWO.divide(3))).multiply(CR.THREE.pow(CR.FIVE.divide(6))).multiply(CR.valueOf(93).sqrt()
        .subtract(9).pow(CR.ONE_THIRD)
        .add(CR.NINE
          .add(CR.valueOf(93).sqrt()).pow(CR.ONE_THIRD))));
  }
}
