package irvine.oeis.a121;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A121417 Column 1 of triangle A121416.
 * @author Gregory Morse
 */
public class A121417 extends TriangleSelector {

  /** Construct the sequence. */
  public A121417() {
    super(0, new A121416(), 0, n -> new int[] {n + 1, 1});
  }
}
