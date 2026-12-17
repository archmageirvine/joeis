package irvine.oeis.a020;

import irvine.oeis.recur.HolonomicRecurrence;

/**
 * A020925 Expansion of (1-4*x)^(13/2).
 * @author Sean A. Irvine
 */
public class A020925 extends HolonomicRecurrence {

  /** Construct the sequence. */
  public A020925() {
    super(0, "[[0],[-30,4],[0,-1]]", "[1]", 0);
  }
}
