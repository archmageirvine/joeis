package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009144 Expansion of cosh(sin(x))/cos(x).
 * @author Sean A. Irvine
 */
public class A009144 extends EgfSequence {

  /** Construct the sequence. */
  public A009144() {
    super(0, 2, "cosh(sin(x))/cos(x)");
  }
}
