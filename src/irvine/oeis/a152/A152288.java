package irvine.oeis.a152;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A152288 Column 2 of triangle A152285.
 * @author Gregory Morse
 */
public class A152288 extends TriangleSelector {

  /** Construct the sequence. */
  public A152288() {
    super(0, new A152285(), 0, n -> new int[] {n + 2, 2});
  }
}
