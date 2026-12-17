package irvine.oeis.a020;

import irvine.oeis.recur.HolonomicRecurrence;

/**
 * A020923 Expansion of (1-4*x)^(11/2).
 * @author Sean A. Irvine
 */
public class A020923 extends HolonomicRecurrence {

  /** Construct the sequence. */
  public A020923() {
    super(0, "[[0],[-26,4],[0,-1]]", "[1]", 0);
  }
}
