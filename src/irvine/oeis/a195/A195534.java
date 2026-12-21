package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195534 Hypotenuses of primitive Pythagorean triples in A195532 and A195533.
 * @author Gregory Morse
 */
public class A195534 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195534() {
    super(CR.FIVE.sqrt(), Component.HYPOTENUSE);
  }
}
