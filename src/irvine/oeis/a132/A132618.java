package irvine.oeis.a132;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A132618 Column 2 of triangle A132615.
 * @author Gregory Morse
 */
public class A132618 extends TriangleSelector {

  /** Construct the sequence. */
  public A132618() {
    super(0, new A132615(), 0, n -> new int[] {n + 2, 2});
  }
}
