package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012281 Expansion of e.g.f. sin(sin(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012281 extends EgfSequence {

  /** Construct the sequence. */
  public A012281() {
    super(0, "sin((sin(x)*log(1+x)))");
  }
}
