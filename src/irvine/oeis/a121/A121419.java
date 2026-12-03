package irvine.oeis.a121;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A121419 Column 2 of triangle A121416.
 * @author Gregory Morse
 */
public class A121419 extends TriangleSelector {

  /** Construct the sequence. */
  public A121419() {
    super(0, new A121416(), 0, n -> new int[] {n + 2, 2});
  }
}
