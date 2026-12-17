package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009646 Expansion of tan(log(1+x))/cos(x).
 * @author Sean A. Irvine
 */
public class A009646 extends EgfSequence {

  /** Construct the sequence. */
  public A009646() {
    super(0, "tan(log(1+x))/cos(x)");
  }
}
