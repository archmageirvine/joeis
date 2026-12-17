package irvine.oeis.a113;

import irvine.oeis.gf.EgfSequence;

/**
 * A113060 a(n) = n!*Sum_{k=0..n} bell(k+1)/k!, n=0,1..., where bell(n) are the Bell numbers, cf. A000110.
 *
 * E.g.f.: exp(exp(x)-1+x)/(1-x)
 * @author Georg Fischer
 */
public class A113060 extends EgfSequence {

  /** Construct the sequence. */
  public A113060() {
    super(0, "exp(((exp(x)-1)+x))/(1-x)");
  }
}
