package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195682 Hypotenuses of primitive Pythagorean triples in A195680 and A195681.
 * @author Gregory Morse
 */
public class A195682 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195682() {
    super(CR.valueOf(12).sqrt(), Component.HYPOTENUSE);
  }
}
