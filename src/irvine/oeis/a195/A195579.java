package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195579 Hypotenuses of primitive Pythagorean triples in A195577 and A195578.
 * @author Gregory Morse
 */
public class A195579 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195579() {
    super(CR.THREE.divide(5), Component.HYPOTENUSE);
  }
}
