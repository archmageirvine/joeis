package irvine.oeis.a002;

import irvine.oeis.recur.HolonomicRecurrence;

/**
 * A002424 Expansion of (1-4*x)^(9/2).
 * @author Sean A. Irvine
 */
public class A002424 extends HolonomicRecurrence {

  /** Construct the sequence. */
  public A002424() {
    super(0, "[[0],[-22,4],[0,-1]]", "[1]", 0);
  }
}
