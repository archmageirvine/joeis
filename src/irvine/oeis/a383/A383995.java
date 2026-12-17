package irvine.oeis.a383;

import irvine.oeis.gf.EgfSequence;

/**
 * A383995 Series expansion of the exponential generating function exp(ff6^!(x)) - 1 where ff6^!(x) = x * (1-3*x-x^2+x^3) / (1+3*x+x^2-x^3).
 * @author Sean A. Irvine
 */
public class A383995 extends EgfSequence {

  /** Construct the sequence. */
  public A383995() {
    super(0, "exp(x*(1-3*x-x^2+x^3)/(1+3*x+x^2-x^3))-1");
  }
}
