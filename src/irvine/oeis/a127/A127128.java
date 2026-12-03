package irvine.oeis.a127;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A127128 Column 1 of triangle A127126.
 * @author Gregory Morse
 */
public class A127128 extends TriangleSelector {

  /** Construct the sequence. */
  public A127128() {
    super(1, new A127126(), 0, n -> new int[] {n, 1});
  }
}
