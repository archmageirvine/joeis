package irvine.oeis.a127;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A127085 Column 2 of triangle A127082.
 * @author Gregory Morse
 */
public class A127085 extends TriangleSelector {

  /** Construct the sequence. */
  public A127085() {
    super(2, new A127082(), 0, n -> new int[] {n, 2});
  }
}
