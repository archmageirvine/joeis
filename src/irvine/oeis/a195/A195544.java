package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195544 Denominators a(n) of Pythagorean approximations b(n)/a(n) to Pi.
 * @author Gregory Morse
 */
public class A195544 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195544() {
    super(CR.PI, Component.DENOMINATOR);
  }
}
