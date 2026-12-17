package irvine.oeis.a263;

import irvine.oeis.triangle.ArraySelector;

/**
 * A263164 Number of lattice paths starting at {n}^6 and ending when any component equals 0, using steps that decrement one or more components by one.
 * @author Gregory Morse
 */
public class A263164 extends ArraySelector {

  /** Construct the sequence. */
  public A263164() {
    super(0, new A263159(), 0, 0, n -> new int[] {n, 6}, true);
  }
}
