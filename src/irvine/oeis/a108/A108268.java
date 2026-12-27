package irvine.oeis.a108;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A108268 Column 2 of triangle A108267.
 * @author Gregory Morse
 */
public class A108268 extends TriangleSelector {

  /** Construct the sequence. */
  public A108268() {
    super(2, new A108267(), 0, n -> new int[] {n, 2});
  }
}
