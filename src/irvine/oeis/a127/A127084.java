package irvine.oeis.a127;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A127084 Column 1 of triangle A127082.
 * @author Gregory Morse
 */
public class A127084 extends TriangleSelector {

  /** Construct the sequence. */
  public A127084() {
    super(1, new A127082(), 0, n -> new int[] {n, 1});
  }
}
