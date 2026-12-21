package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195502 Hypotenuses of primitive Pythagorean triples in A195500 and A195501.
 * @author Gregory Morse
 */
public class A195502 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195502() {
    super(CR.SQRT2, Component.HYPOTENUSE);
  }
}
