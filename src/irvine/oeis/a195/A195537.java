package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195537 Hypotenuses of primitive Pythagorean triples in A195535 and A195536.
 * @author Gregory Morse
 */
public class A195537 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195537() {
    super(CR.SIX.sqrt(), Component.HYPOTENUSE);
  }
}
