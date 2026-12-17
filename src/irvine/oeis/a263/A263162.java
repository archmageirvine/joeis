package irvine.oeis.a263;

import irvine.oeis.triangle.ArraySelector;

/**
 * A263162 Number of lattice paths starting at {n}^4 and ending when any component equals 0, using steps that decrement one or more components by one.
 * @author Gregory Morse
 */
public class A263162 extends ArraySelector {

  /** Construct the sequence. */
  public A263162() {
    super(0, new A263159(), 0, 0, n -> new int[] {n, 4}, true);
  }
}
