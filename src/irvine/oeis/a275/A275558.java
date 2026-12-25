package irvine.oeis.a275;

import irvine.oeis.recur.EndofunctionOrbits;

/**
 * A275558 Number of classes of endofunctions of [n] under rotation, complement to n+1 and reversal.
 * @author Gregory Morse
 */
public class A275558 extends EndofunctionOrbits {

  /** Construct the sequence. */
  public A275558() {
    super(true, true, false, true);
  }
}
