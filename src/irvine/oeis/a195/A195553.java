package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195553 Denominators a(n) of Pythagorean approximations b(n)/a(n) to 5/2.
 * @author Gregory Morse
 */
public class A195553 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195553() {
    super(CR.FIVE.divide(2), Component.DENOMINATOR);
  }
}
