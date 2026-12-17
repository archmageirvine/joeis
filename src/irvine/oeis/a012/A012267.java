package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012267 Expansion of e.g.f. arcsin(log(x+1)^2).
 * @author Sean A. Irvine
 */
public class A012267 extends EgfSequence {

  /** Construct the sequence. */
  public A012267() {
    super(0, "asin((log(1+x)^2))");
  }
}
