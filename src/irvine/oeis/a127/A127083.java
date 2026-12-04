package irvine.oeis.a127;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A127083 Column 0 and row sums of triangle A127082.
 * @author Gregory Morse
 */
public class A127083 extends TriangleSelector {

  /** Construct the sequence. */
  public A127083() {
    super(0, new A127082(), 0, n -> new int[] {n, 0});
  }
}
