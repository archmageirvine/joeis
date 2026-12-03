package irvine.oeis.a109;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A109155 Column 2 of triangle A109152.
 * @author Gregory Morse
 */
public class A109155 extends TriangleSelector {

  /** Construct the sequence. */
  public A109155() {
    super(0, new A109152(), 0, n -> new int[] {n + 2, 2});
  }
}
