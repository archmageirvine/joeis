package irvine.oeis.a115;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A115083 Column 2 of triangle A115080.
 * @author Gregory Morse
 */
public class A115083 extends TriangleSelector {

  /** Construct the sequence. */
  public A115083() {
    super(0, new A115080(), 0, n -> new int[] {n + 2, 2});
  }
}
