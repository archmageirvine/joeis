package irvine.oeis.a132;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A132847 Column 1 of triangle A132845.
 * @author Gregory Morse
 */
public class A132847 extends TriangleSelector {

  /** Construct the sequence. */
  public A132847() {
    super(0, new A132845(), 0, n -> new int[] {n + 1, 1});
  }
}
