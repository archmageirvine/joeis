package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195687 Denominators a(n) of Pythagorean approximations b(n)/a(n) to (1+sqrt(5))/2 (the golden ratio).
 * @author Gregory Morse
 */
public class A195687 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195687() {
    super(CR.PHI, Component.DENOMINATOR);
  }
}
