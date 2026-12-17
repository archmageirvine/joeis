package irvine.oeis.a403;

import irvine.oeis.recur.HolonomicRecurrence;

/**
 * A403215 Denominators of the convergents of the generalized continued fraction 7 + 2/(31 + 72/(69 + ...)), with partial denominators 7*n^2 + 17*n + 7 and partial numerators 2*n^2*(2*n-1)^2, whose limit is 1/(Pi-3).
 * @author Gregory Morse
 */
public class A403215 extends HolonomicRecurrence {

  /** Construct the sequence. */
  public A403215() {
    super(0, "[[0],[0,0,-2,8,-8],[-7,-17,-7],[1]]", "[1,31]", 0);
  }
}
