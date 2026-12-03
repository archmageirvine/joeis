package irvine.oeis.a112;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A112913 Column 2 of triangle A112911.
 * @author Gregory Morse
 */
public class A112913 extends TriangleSelector {

  /** Construct the sequence. */
  public A112913() {
    super(0, new A112911(), 0, n -> new int[] {n + 2, 2});
  }
}
