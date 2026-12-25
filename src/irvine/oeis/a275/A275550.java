package irvine.oeis.a275;

import irvine.oeis.recur.EndofunctionOrbits;

/**
 * A275550 Number of classes of endofunctions of [n] under reversal and complement to n+1.
 * @author Gregory Morse
 */
public class A275550 extends EndofunctionOrbits {

  /** Construct the sequence. */
  public A275550() {
    super(false, true, false, true);
  }
}
