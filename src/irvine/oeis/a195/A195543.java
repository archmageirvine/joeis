package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195543 Hypotenuses of primitive Pythagorean triples in A195541 and A195542.
 * @author Gregory Morse
 */
public class A195543 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195543() {
    super(CR.E, Component.HYPOTENUSE);
  }
}
