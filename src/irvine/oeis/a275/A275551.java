package irvine.oeis.a275;

import irvine.oeis.recur.EndofunctionOrbits;

/**
 * A275551 Number of classes of endofunctions of [n] under vertical translation mod n and reversal.
 * @author Gregory Morse
 */
public class A275551 extends EndofunctionOrbits {

  /** Construct the sequence. */
  public A275551() {
    super(false, true, true, false);
  }
}
