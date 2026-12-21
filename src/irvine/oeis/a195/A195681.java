package irvine.oeis.a195;

import irvine.math.cr.CR;
import irvine.oeis.cons.PythagoreanApproximationSequence;

/**
 * A195681 Numerators b(n) of Pythagorean approximations b(n)/a(n) to sqrt(12).
 * @author Gregory Morse
 */
public class A195681 extends PythagoreanApproximationSequence {

  /** Construct the sequence. */
  public A195681() {
    super(CR.valueOf(12).sqrt(), Component.NUMERATOR);
  }
}
