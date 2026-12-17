package irvine.oeis.a318;

import irvine.oeis.gf.EgfSequence;

/**
 * A318000 E.g.f.: log( 2*cosh(x) / (1 + sqrt(1 - 2*sinh(2*x))) ).
 *
 * E.g.f.: log( 2*cosh(x) / (1 + sqrt(1 - 2*sinh(2*x))) )
 * @author Georg Fischer
 */
public class A318000 extends EgfSequence {

  /** Construct the sequence. */
  public A318000() {
    super(1, "log(((2*cosh(x))/(1+exp((log((1-(2*sinh((2*x)))))*(1/2))))))");
  }
}
