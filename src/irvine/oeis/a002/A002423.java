package irvine.oeis.a002;

import irvine.oeis.recur.HolonomicRecurrence;

/**
 * A002423 Expansion of (1-4*x)^(7/2).
 * @author Sean A. Irvine
 */
public class A002423 extends HolonomicRecurrence {

  /** Construct the sequence. */
  public A002423() {
    super(0, "[[0],[-18,4],[0,-1]]", "[1]", 0);
  }
}
