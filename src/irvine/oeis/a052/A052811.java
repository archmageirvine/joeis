package irvine.oeis.a052;

import irvine.oeis.gf.EgfSequence;

/**
 * A052811 A simple grammar: sequences of pairs of cycles.
 * @author Sean A. Irvine
 */
public class A052811 extends EgfSequence {

  /** Construct the sequence. */
  public A052811() {
    super(0, "1/(1-(log((1-x))^2))");
  }
}
