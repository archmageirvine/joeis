package irvine.oeis.a127;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A127127 Column 0 of triangle A127126.
 * @author Gregory Morse
 */
public class A127127 extends TriangleSelector {

  /** Construct the sequence. */
  public A127127() {
    super(0, new A127126(), 0, n -> new int[] {n, 0});
  }
}
