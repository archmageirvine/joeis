package irvine.oeis.a135;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A135889
 * @author Gregory Morse
 */
public class A135889 extends TriangleSelector {

  /** Construct the sequence. */
  public A135889() {
    super(0, new A135888(), 0, 0, n -> new int[] {n, 0}, true);
  }
}
