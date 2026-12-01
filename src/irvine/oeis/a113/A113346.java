package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113346 Column 0 of triangle A113345, also equals column 0 of A113350.
 * @author Gregory Morse
 */
public class A113346 extends TriangleSelector {

  /** Construct the sequence. */
  public A113346() {
    super(0, new A113345(), 0, n -> new int[] {n, 0});
  }
}
