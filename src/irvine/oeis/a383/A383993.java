package irvine.oeis.a383;

import irvine.oeis.gf.EgfSequence;

/**
 * A383993 Series expansion of the exponential generating function exp(tridup^!(x)) - 1 where tridup^!(x) = x / ((1+x) * (1+2*x)).
 * @author Sean A. Irvine
 */
public class A383993 extends EgfSequence {

  /** Construct the sequence. */
  public A383993() {
    super(0, "exp(x/((1+x)*(1+2*x)))-1");
  }
}
