package irvine.oeis.a132;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A132617 Column 1 of triangle A132615.
 * @author Gregory Morse
 */
public class A132617 extends TriangleSelector {

  /** Construct the sequence. */
  public A132617() {
    super(0, new A132615(), 0, n -> new int[] {n + 1, 1});
  }
}
