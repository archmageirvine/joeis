package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195636 Hypotenuses of primitive Pythagorean triples in A195634 and A195635.
 * @author Gregory Morse
 */
public class A195636 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195636() {
    super(CR.THREE.divide(4).sqrt(), Component.HYPOTENUSE);
  }
}
