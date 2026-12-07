package irvine.oeis.a109;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A109153 Column 0 of triangle A109152.
 * @author Gregory Morse
 */
public class A109153 extends TriangleSelector {

  /** Construct the sequence. */
  public A109153() {
    super(0, new A109152(), 0, n -> new int[] {n, 0});
  }
}
