package irvine.oeis.a121;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A121423 Column 2 of triangle A121420.
 * @author Gregory Morse
 */
public class A121423 extends TriangleSelector {

  /** Construct the sequence. */
  public A121423() {
    super(0, new A121420(), 0, n -> new int[] {n + 2, 2});
  }
}
