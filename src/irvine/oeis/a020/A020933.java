package irvine.oeis.a020;

import irvine.oeis.recur.HolonomicRecurrence;

/**
 * A020933 Expansion of (1-4*x)^(21/2).
 * @author Sean A. Irvine
 */
public class A020933 extends HolonomicRecurrence {

  /** Construct the sequence. */
  public A020933() {
    super(0, "[[0],[-46,4],[0,-1]]", "[1]", 0);
  }
}
