package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195633 Hypotenuses of primitive Pythagorean triples in A195631 and A195632.
 * @author Gregory Morse
 */
public class A195633 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195633() {
    super(CR.TWO.divide(3).sqrt(), Component.HYPOTENUSE);
  }
}
