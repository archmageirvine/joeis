package irvine.oeis.a121;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A121418 Column 0 of triangle A121416.
 * @author Gregory Morse
 */
public class A121418 extends TriangleSelector {

  /** Construct the sequence. */
  public A121418() {
    super(0, new A121416(), 0, n -> new int[] {n, 0});
  }
}
