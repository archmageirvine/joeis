package irvine.oeis.a263;

import irvine.oeis.triangle.ArraySelector;

/**
 * A263167 Number of lattice paths starting at {n}^9 and ending when any component equals 0, using steps that decrement one or more components by one.
 * @author Gregory Morse
 */
public class A263167 extends ArraySelector {

  /** Construct the sequence. */
  public A263167() {
    super(0, new A263159(), 0, 0, n -> new int[] {n, 9}, true);
  }
}
