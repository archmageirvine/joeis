package irvine.oeis.a132;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A132848 Column 2 of triangle A132845.
 * @author Gregory Morse
 */
public class A132848 extends TriangleSelector {

  /** Construct the sequence. */
  public A132848() {
    super(0, new A132845(), 0, n -> new int[] {n + 2, 2});
  }
}
