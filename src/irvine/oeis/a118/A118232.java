package irvine.oeis.a118;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A118232 Column 1 of triangle A118231.
 * @author Gregory Morse
 */
public class A118232 extends TriangleSelector {

  /** Construct the sequence. */
  public A118232() {
    super(1, new A118231(), 1, n -> new int[] {n, 1});
  }
}
