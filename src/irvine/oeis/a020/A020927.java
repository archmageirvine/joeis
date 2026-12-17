package irvine.oeis.a020;

import irvine.oeis.recur.HolonomicRecurrence;

/**
 * A020927 Expansion of (1-4*x)^(15/2).
 * @author Sean A. Irvine
 */
public class A020927 extends HolonomicRecurrence {

  /** Construct the sequence. */
  public A020927() {
    super(0, "[[0],[-34,4],[0,-1]]", "[1]", 0);
  }
}
