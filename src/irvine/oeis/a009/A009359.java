package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009359 Expansion of log(1 + sinh(x)*sin(x)).
 * @author Sean A. Irvine
 */
public class A009359 extends EgfSequence {

  /** Construct the sequence. */
  public A009359() {
    super(0, 2, "log(1 + sinh(x)*sin(x))");
  }
}
