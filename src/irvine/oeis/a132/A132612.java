package irvine.oeis.a132;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A132612 Column 1 of triangle A132610.
 * @author Gregory Morse
 */
public class A132612 extends TriangleSelector {

  /** Construct the sequence. */
  public A132612() {
    super(0, new A132610(), 0, n -> new int[] {n + 1, 1});
  }
}
