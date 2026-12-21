package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195546 Hypotenuses of primitive Pythagorean triples in A195544 and A195545.
 * @author Gregory Morse
 */
public class A195546 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195546() {
    super(CR.PI, Component.HYPOTENUSE);
  }
}
