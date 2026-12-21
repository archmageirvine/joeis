package irvine.oeis.a294;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A294815 Number of permutations of [n] avoiding {2143, 4132, 1324}.
 * @author Gregory Morse
 */
public class A294815 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A294815() {
    super(0, "((2-10*x+16*x^2-8*x^3+x^4)*(2/(1+sqrt(1-4*x)))-1+4*x-5*x^2+x^3)/((1-x)^2*(1-3*x+x^2))");
  }
}
