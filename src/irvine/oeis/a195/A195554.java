package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195554 Numerators b(n) of Pythagorean approximations b(n)/a(n) to 5/2.
 * @author Gregory Morse
 */
public class A195554 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195554() {
    super(CR.FIVE.divide(2), Component.NUMERATOR);
  }
}
