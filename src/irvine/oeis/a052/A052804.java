package irvine.oeis.a052;

import irvine.oeis.gf.EgfSequence;

/**
 * A052804 A simple grammar: cycles of rooted cycles.
 * @author Sean A. Irvine
 */
public class A052804 extends EgfSequence {

  /** Construct the sequence. */
  public A052804() {
    super(0, "log(-1/(-1+log(-1/(-1+x))*x))");
  }
}
