package irvine.oeis.a383;

import irvine.oeis.gf.EgfSequence;

/**
 * A383994 Series expansion of the exponential generating function exp(wnp^!(x)) - 1 where wnp^!(x) = log(1+x) - x^2/(1+x).
 * @author Sean A. Irvine
 */
public class A383994 extends EgfSequence {

  /** Construct the sequence. */
  public A383994() {
    super(0, "exp(log(1+x)-x^2/(1+x))-1");
  }
}
