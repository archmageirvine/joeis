package irvine.oeis.a294;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A294822 Number of permutations of [n] avoiding {1243, 1324, 2431}.
 * @author Gregory Morse
 */
public class A294822 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A294822() {
    super(0, "((1-6*x+13*x^2-11*x^3+4*x^4)*(1-2*x)*(2/(1+sqrt(1-4*x)))-(1-6*x+12*x^2-8*x^3+2*x^4)*(1-x))"
      + "/((1-x)^2*(1-2*x))/x^2");
  }
}
