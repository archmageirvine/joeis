package irvine.oeis.a294;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A294823 Number of permutations of [n] avoiding {1234, 1324, 2341}.
 * @author Gregory Morse
 */
public class A294823 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A294823() {
    super(0, "((1-4*x+5*x^2-3*x^3)*(2/(1+sqrt(1-4*x)))-(1-4*x+6*x^2-4*x^3))/((1-x)^2*(1-2*x))/x");
  }
}
