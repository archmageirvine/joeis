package irvine.oeis.a135;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A135884 Column 3 of triangle A135880.
 * @author Gregory Morse
 */
public class A135884 extends TriangleSelector {

  /** Construct the sequence. */
  public A135884() {
    super(0, new A135880(), 0, 0, n -> new int[] {n + 3, 3}, true);
  }
}
