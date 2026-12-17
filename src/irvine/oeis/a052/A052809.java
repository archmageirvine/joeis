package irvine.oeis.a052;

import irvine.oeis.gf.EgfSequence;

/**
 * A052809 A simple grammar: number of cycles of cycles.
 * @author Sean A. Irvine
 */
public class A052809 extends EgfSequence {

  /** Construct the sequence. */
  public A052809() {
    super(0, "-(x*log(1+log((1-x))))");
  }
}
