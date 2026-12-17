package irvine.oeis.a052;

import irvine.oeis.gf.EgfSequence;

/**
 * A052822 A simple grammar: pairs of cycles of cycles.
 * @author Sean A. Irvine
 */
public class A052822 extends EgfSequence {

  /** Construct the sequence. */
  public A052822() {
    super(0, "log(1+log((1-x)))^2");
  }
}
