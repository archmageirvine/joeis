package irvine.oeis.a294;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A294696 Number of permutations of [n] avoiding {1423, 2341, 3124}.
 * @author Gregory Morse
 */
public class A294696 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A294696() {
    super(0, "(1-9*x+35*x^2-77*x^3+107*x^4-97*x^5+55*x^6-17*x^7+x^8)*(2/(1+sqrt(1-4*x)))"
      + "/((1-x)^5*(1-4*x+5*x^2-3*x^3))");
  }
}
