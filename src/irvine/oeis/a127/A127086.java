package irvine.oeis.a127;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A127086 Column 3 of triangle A127082.
 * @author Gregory Morse
 */
public class A127086 extends TriangleSelector {

  /** Construct the sequence. */
  public A127086() {
    super(3, new A127082(), 0, n -> new int[] {n, 3});
  }
}
