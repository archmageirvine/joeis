package irvine.oeis.a094;

import irvine.math.function.Functions;
import irvine.oeis.base.DigitWeightFixedPoints;

/**
 * A094209 Numbers n such that the sum of n's digits times the sum of the factorials of n's digits is equal to n.
 * @author Georg Fischer, Gregory Morse
 */
public class A094209 extends DigitWeightFixedPoints {

  /** Construct the sequence. */
  public A094209() {
    super(10, d -> Functions.FACTORIAL.l(d), Scale.SUM);
  }
}
