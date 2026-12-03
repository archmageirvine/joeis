package irvine.oeis.a126;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A126463 Column 3 of triangle A126460.
 * @author Gregory Morse
 */
public class A126463 extends TriangleSelector {

  /** Construct the sequence. */
  public A126463() {
    super(0, new A126460(), 0, n -> new int[] {n + 3, 3});
  }
}
