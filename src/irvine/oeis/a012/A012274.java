package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012274 Expansion of e.g.f.: sech(log(x+1)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012274 extends EgfSequence {

  /** Construct the sequence. */
  public A012274() {
    super(0, "sech((log(1+x)^2))");
  }
}
