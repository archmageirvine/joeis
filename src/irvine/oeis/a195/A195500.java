package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195500 Denominators a(n) of Pythagorean approximations b(n)/a(n) to sqrt(2).
 * @author Gregory Morse
 */
public class A195500 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195500() {
    super(CR.SQRT2, Component.DENOMINATOR);
  }
}
