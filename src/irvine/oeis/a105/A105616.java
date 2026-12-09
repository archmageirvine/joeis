package irvine.oeis.a105;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A105616 Column 1 of triangle A105615.
 * @author Gregory Morse
 */
public class A105616 extends TriangleSelector {

  /** Construct the sequence. */
  public A105616() {
    super(0, new A105615(), 0, n -> new int[] {n + 1, 1});
  }
}
