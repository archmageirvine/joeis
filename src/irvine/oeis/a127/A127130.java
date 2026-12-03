package irvine.oeis.a127;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A127130 Column 3 of triangle A127126.
 * @author Gregory Morse
 */
public class A127130 extends TriangleSelector {

  /** Construct the sequence. */
  public A127130() {
    super(3, new A127126(), 0, n -> new int[] {n, 3});
  }
}
