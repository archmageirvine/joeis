package irvine.oeis.a132;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A132613 Column 2 of triangle A132610.
 * @author Gregory Morse
 */
public class A132613 extends TriangleSelector {

  /** Construct the sequence. */
  public A132613() {
    super(0, new A132610(), 0, n -> new int[] {n + 2, 2});
  }
}
