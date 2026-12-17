package irvine.oeis.a383;

import irvine.oeis.gf.EgfSequence;

/**
 * A383992 Series expansion of the exponential generating function exp(arbustive(x)) - 1 where arbustive(x) = (log(1+x) - x^2) / (1+x).
 * @author Sean A. Irvine
 */
public class A383992 extends EgfSequence {

  /** Construct the sequence. */
  public A383992() {
    super(0, "exp((log(1+x)-x^2)/(1+x))-1");
  }
}
