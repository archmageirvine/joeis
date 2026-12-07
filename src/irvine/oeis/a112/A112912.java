package irvine.oeis.a112;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A112912 Column 1 of triangle A112911.
 * @author Gregory Morse
 */
public class A112912 extends TriangleSelector {

  /** Construct the sequence. */
  public A112912() {
    super(0, new A112911(), 0, n -> new int[] {n + 1, 1});
  }
}
