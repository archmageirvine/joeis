package irvine.oeis.a020;

import irvine.oeis.recur.HolonomicRecurrence;

/**
 * A020929 Expansion of (1-4*x)^(17/2).
 * @author Sean A. Irvine
 */
public class A020929 extends HolonomicRecurrence {

  /** Construct the sequence. */
  public A020929() {
    super(0, "[[0],[-38,4],[0,-1]]", "[1]", 0);
  }
}
