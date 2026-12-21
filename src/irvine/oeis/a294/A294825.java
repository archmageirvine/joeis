package irvine.oeis.a294;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A294825 Number of permutations of [n] avoiding {2431, 1324, 1342}.
 * @author Gregory Morse
 */
public class A294825 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A294825() {
    super(0, "((1-5*x+8*x^2-5*x^3)*(2/(1+sqrt(1-4*x)))-1+4*x-4*x^2+x^3)/(1-2*x)/x^2");
  }
}
