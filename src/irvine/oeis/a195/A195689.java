package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195689 Hypotenuses of primitive Pythagorean triples in A195687 and A195688.
 * @author Gregory Morse
 */
public class A195689 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195689() {
    super(CR.PHI, Component.HYPOTENUSE);
  }
}
