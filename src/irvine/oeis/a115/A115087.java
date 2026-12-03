package irvine.oeis.a115;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A115087 Column 1 of triangle A115085.
 * @author Gregory Morse
 */
public class A115087 extends TriangleSelector {

  /** Construct the sequence. */
  public A115087() {
    super(0, new A115085(), 0, n -> new int[] {n + 1, 1});
  }
}
