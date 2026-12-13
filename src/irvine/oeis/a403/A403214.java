package irvine.oeis.a403;

import irvine.oeis.recur.HolonomicRecurrence;

/**
 * A403214 allocated for Maher El Hmissi.
 * @author Gregory Morse
 */
public class A403214 extends HolonomicRecurrence {

  /** Construct the sequence. */
  public A403214() {
    super(0, "[[0],[0,0,-2,8,-8],[-7,-17,-7],[1]]", "[7,219]", 0);
  }
}
