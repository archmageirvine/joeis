package irvine.oeis.a020;

import irvine.oeis.recur.HolonomicRecurrence;

/**
 * A020931 Expansion of (1-4*x)^(19/2).
 * @author Sean A. Irvine
 */
public class A020931 extends HolonomicRecurrence {

  /** Construct the sequence. */
  public A020931() {
    super(0, "[[0],[-42,4],[0,-1]]", "[1]", 0);
  }
}
