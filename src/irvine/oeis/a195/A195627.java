package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195627 Hypotenuses of primitive Pythagorean triples in A195625 and A195626.
 * @author Gregory Morse
 */
public class A195627 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195627() {
    super(CR.HALF.sqrt(), Component.HYPOTENUSE);
  }
}
