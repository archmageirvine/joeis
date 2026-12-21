package irvine.oeis.a294;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A294824 Number of permutations of [n] avoiding {1324, 2413, 2431}.
 * @author Gregory Morse
 */
public class A294824 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A294824() {
    super(0, "1+x*(1-4*x+4*x^2-x^3-x*(1-4*x+2*x^2)*(2/(1+sqrt(1-4*x))))"
      + "/((1-3*x+x^2)*(1-3*x+x^2-x*(1-2*x)*(2/(1+sqrt(1-4*x)))))");
  }
}
