package irvine.oeis.a132;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A132621 Column 0 of triangle A132620.
 * @author Gregory Morse
 */
public class A132621 extends TriangleSelector {

  /** Construct the sequence. */
  public A132621() {
    super(0, new A132620(), 0, n -> new int[] {n, 0});
  }
}
