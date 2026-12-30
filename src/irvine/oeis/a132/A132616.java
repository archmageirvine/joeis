package irvine.oeis.a132;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A132616 Column 0 of triangle A132615.
 * @author Gregory Morse
 */
public class A132616 extends TriangleSelector {

  /** Construct the sequence. */
  public A132616() {
    super(0, new A132615(), 0, n -> new int[] {n, 0});
  }
}
