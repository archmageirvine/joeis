package irvine.oeis.a132;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A132987 Column 0 of triangle A132986.
 * @author Gregory Morse
 */
public class A132987 extends TriangleSelector {

  /** Construct the sequence. */
  public A132987() {
    super(0, new A132986(), 0, n -> new int[] {n, 0});
  }
}
