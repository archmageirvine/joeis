package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009104 Expansion of e.g.f. cos(x)/cos(sin(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A009104 extends EgfSequence {

  /** Construct the sequence. */
  public A009104() {
    super(0, 2, "cos(x)/cos(sin(x))");
  }
}
