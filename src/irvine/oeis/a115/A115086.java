package irvine.oeis.a115;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A115086 Column 0 of triangle A115085.
 * @author Gregory Morse
 */
public class A115086 extends TriangleSelector {

  /** Construct the sequence. */
  public A115086() {
    super(0, new A115085(), 0, n -> new int[] {n, 0});
  }
}
