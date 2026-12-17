package irvine.oeis.a052;

import irvine.oeis.gf.EgfSequence;

/**
 * A052830 A simple grammar: sequences of rooted cycles.
 * @author Sean A. Irvine
 */
public class A052830 extends EgfSequence {

  /** Construct the sequence. */
  public A052830() {
    super(0, "1/(1-x*log(1/(1-x)))");
  }
}
