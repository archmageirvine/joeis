package irvine.oeis.a105;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A105617 Column 2 of triangle A105615.
 * @author Gregory Morse
 */
public class A105617 extends TriangleSelector {

  /** Construct the sequence. */
  public A105617() {
    super(0, new A105615(), 0, n -> new int[] {n + 2, 2});
  }
}
