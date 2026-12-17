package irvine.oeis.a263;

import irvine.oeis.triangle.ArraySelector;

/**
 * A263160 Number of lattice paths starting at {n}^n and ending when n or any component equals 0 and using steps that decrement one or more components by one.
 * @author Gregory Morse
 */
public class A263160 extends ArraySelector {

  /** Construct the sequence. */
  public A263160() {
    super(0, new A263159(), 0, 0, n -> new int[] {n, n}, true);
  }
}
