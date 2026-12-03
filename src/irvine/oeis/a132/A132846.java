package irvine.oeis.a132;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A132846 Column 0 of triangle A132845.
 * @author Gregory Morse
 */
public class A132846 extends TriangleSelector {

  /** Construct the sequence. */
  public A132846() {
    super(0, new A132845(), 0, n -> new int[] {n, 0});
  }
}
