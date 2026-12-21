package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195574 Denominators a(n) of Pythagorean approximations b(n)/a(n) to 2/5.
 * @author Gregory Morse
 */
public class A195574 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195574() {
    super(CR.TWO.divide(5), Component.DENOMINATOR);
  }
}
