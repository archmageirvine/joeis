package irvine.oeis.a343;

import irvine.math.cr.CR;
import irvine.oeis.LambdaSequence;

/**
 * A343946 Surface area of a right prism whose base is a regular n-gon with unit side length and unit height (rounded to the nearest integer).
 * @author Gregory Morse
 */
public class A343946 extends LambdaSequence {

  /** Construct the sequence. */
  public A343946() {
    super(3, n -> CR.PI.divide(n).tan().inverse().multiply(n).divide(2).round().add(n));
  }
}
