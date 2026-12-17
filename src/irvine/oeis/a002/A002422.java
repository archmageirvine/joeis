package irvine.oeis.a002;

import irvine.oeis.recur.HolonomicRecurrence;

/**
 * A002422 Expansion of (1-4*x)^(5/2).
 * @author Sean A. Irvine
 */
public class A002422 extends HolonomicRecurrence {

  /** Construct the sequence. */
  public A002422() {
    super(0, "[[0],[-14,4],[0,-1]]", "[1]", 0);
  }
}
