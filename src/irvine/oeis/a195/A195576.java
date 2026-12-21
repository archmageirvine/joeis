package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195576 Hypotenuses of primitive Pythagorean triples in A195574 and A195575.
 * @author Gregory Morse
 */
public class A195576 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195576() {
    super(CR.TWO.divide(5), Component.HYPOTENUSE);
  }
}
