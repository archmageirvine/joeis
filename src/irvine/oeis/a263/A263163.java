package irvine.oeis.a263;

import irvine.oeis.triangle.ArraySelector;

/**
 * A263163 Number of lattice paths starting at {n}^5 and ending when any component equals 0, using steps that decrement one or more components by one.
 * @author Gregory Morse
 */
public class A263163 extends ArraySelector {

  /** Construct the sequence. */
  public A263163() {
    super(0, new A263159(), 0, 0, n -> new int[] {n, 5}, true);
  }
}
