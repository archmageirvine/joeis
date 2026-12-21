package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195565 Denominators a(n) of Pythagorean approximations b(n)/a(n) to 5/4.
 * @author Gregory Morse
 */
public class A195565 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195565() {
    super(CR.FIVE.divide(4), Component.DENOMINATOR);
  }
}
