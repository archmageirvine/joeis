package irvine.oeis.a294;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A294820 Number of permutations of [n] avoiding {1324, 2341, 1243}.
 * @author Gregory Morse
 */
public class A294820 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A294820() {
    super(0, "((1-7*x+19*x^2-25*x^3+13*x^4+4*x^5-5*x^6+x^7)*(2/(1+sqrt(1-4*x)))-1+7*x-19*x^2+23*x^3-7*x^4-7*x^5+4*x^6)"
      + "/((1-x)^2*(1-3*x+x^2)*(1-x-x^2))/x");
  }
}
