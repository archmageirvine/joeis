package irvine.oeis.a102;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A102917 Column 0 of triangle A102916.
 * @author Gregory Morse
 */
public class A102917 extends TriangleSelector {

  /** Construct the sequence. */
  public A102917() {
    super(0, new A102916(), 0, n -> new int[] {n, 0});
  }
}
