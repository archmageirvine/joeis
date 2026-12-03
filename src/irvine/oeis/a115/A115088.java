package irvine.oeis.a115;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A115088 Column 2 of triangle A115085.
 * @author Gregory Morse
 */
public class A115088 extends TriangleSelector {

  /** Construct the sequence. */
  public A115088() {
    super(0, new A115085(), 0, n -> new int[] {n + 2, 2});
  }
}
