package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195540 Hypotenuses of primitive Pythagorean triples in A195538 and A195539.
 * @author Gregory Morse
 */
public class A195540 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195540() {
    super(CR.EIGHT.sqrt(), Component.HYPOTENUSE);
  }
}
