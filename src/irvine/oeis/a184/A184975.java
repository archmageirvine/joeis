package irvine.oeis.a184;

import irvine.oeis.gf.EgfSequence;

/**
 * A184975 Expansion of e.g.f. exp((1-sqrt(1-4*log(1+x)))/2).
 *
 * E.g.f.: exp((1-sqrt(1-4*log(1+x)))/2)
 * @author Georg Fischer
 */
public class A184975 extends EgfSequence {

  /** Construct the sequence. */
  public A184975() {
    super(0, "exp(((1-exp((log((1-(4*log((1+x)))))*(1/2))))/2))");
  }
}
