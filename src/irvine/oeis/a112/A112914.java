package irvine.oeis.a112;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A112914 Column 3 of triangle A112911.
 * @author Gregory Morse
 */
public class A112914 extends TriangleSelector {

  /** Construct the sequence. */
  public A112914() {
    super(0, new A112911(), 0, n -> new int[] {n + 3, 3});
  }
}
