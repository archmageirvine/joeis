package irvine.oeis.a275;

import irvine.oeis.recur.EndofunctionOrbits;

/**
 * A275554 Number of classes of endofunctions of [n] under vertical translation mod n, rotation and complement to n+1.
 * @author Gregory Morse
 */
public class A275554 extends EndofunctionOrbits {

  /** Construct the sequence. */
  public A275554() {
    super(true, false, true, true);
  }
}
