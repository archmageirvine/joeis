package irvine.oeis.a211;

import irvine.oeis.gf.EgfSequence;

/**
 * A211193 E.g.f.: exp((1+x)^(1+x)-1).
 *
 * E.g.f.: exp((1+x)^(1+x)-1)
 * @author Georg Fischer
 */
public class A211193 extends EgfSequence {

  /** Construct the sequence. */
  public A211193() {
    super(0, "exp((exp((log((1+x))*(1+x)))-1))");
  }
}
