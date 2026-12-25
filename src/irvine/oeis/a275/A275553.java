package irvine.oeis.a275;

import irvine.oeis.recur.EndofunctionOrbits;

/**
 * A275553 Number of classes of endofunctions of [n] under vertical translation mod n, complement to n+1 and reversal.
 * @author Gregory Morse
 */
public class A275553 extends EndofunctionOrbits {

  /** Construct the sequence. */
  public A275553() {
    super(false, true, true, true);
  }
}
