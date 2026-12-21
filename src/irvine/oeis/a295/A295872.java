package irvine.oeis.a295;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A295872 Decimal expansion of the first Ramanujan trigonometric constant (negated).
 * @author Gregory Morse
 */
public class A295872 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A295872() {
    super(0, CR.FIVE.subtract(CR.SEVEN.pow(CR.ONE_THIRD).multiply(3)).negate().divide(2).pow(CR.ONE_THIRD));
  }
}
