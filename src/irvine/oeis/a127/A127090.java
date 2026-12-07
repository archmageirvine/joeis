package irvine.oeis.a127;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A127090 Central terms of triangle A127082; a(n) = A127082(2*n,n).
 * @author Gregory Morse
 */
public class A127090 extends TriangleSelector {

  /** Construct the sequence. */
  public A127090() {
    super(0, new A127082(), 0, n -> new int[] {2 * n, n});
  }
}
