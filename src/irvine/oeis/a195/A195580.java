package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195580 Denominators a(n) of Pythagorean approximations b(n)/a(n) to 4/5.
 * @author Gregory Morse
 */
public class A195580 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195580() {
    super(CR.FOUR.divide(5), Component.DENOMINATOR);
  }
}
