package irvine.oeis.a275;

import irvine.oeis.recur.EndofunctionOrbits;

/**
 * A275552 Number of classes of endofunctions of [n] under vertical translation mod n and complement to n+1.
 * @author Gregory Morse
 */
public class A275552 extends EndofunctionOrbits {

  /** Construct the sequence. */
  public A275552() {
    super(false, false, true, true);
  }
}
