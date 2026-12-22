package irvine.oeis.a400;

import irvine.oeis.recur.LinearRecurrence;

/**
 * A400059 Number of distinct vertices after n subdivisions of the Penrose P3 (rhombus) "sun" configuration, built from ten Robinson triangles around a central vertex.
 * @author Gregory Morse
 */
public class A400059 extends LinearRecurrence {

  /** Construct the sequence. */
  public A400059() {
    super(0, new long[] {-1, 3, 0, -4, 6, -8, 5}, new long[] {11, 16, 31, 76, 191, 476, 1211});
  }
}
