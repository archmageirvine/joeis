package irvine.oeis.a127;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A127129 Column 2 of triangle A127126.
 * @author Gregory Morse
 */
public class A127129 extends TriangleSelector {

  /** Construct the sequence. */
  public A127129() {
    super(2, new A127126(), 0, n -> new int[] {n, 2});
  }
}
