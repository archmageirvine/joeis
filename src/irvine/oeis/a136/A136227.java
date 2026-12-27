package irvine.oeis.a136;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A136227 Column 1 of triangle A136225; also equals column 0 of triangle A136230.
 * @author Gregory Morse
 */
public class A136227 extends TriangleSelector {

  /** Construct the sequence. */
  public A136227() {
    super(new A136225(), 0, n -> new int[] {n + 1, 1});
  }
}
