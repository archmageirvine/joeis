package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195541 Denominators a(n) of Pythagorean approximations b(n)/a(n) to e.
 * @author Gregory Morse
 */
public class A195541 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195541() {
    super(CR.E, Component.DENOMINATOR);
  }
}
