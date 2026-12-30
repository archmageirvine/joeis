package irvine.oeis.a091;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A091611 Column 1 of triangle A091604.
 * @author Gregory Morse
 */
public class A091611 extends TriangleSelector {

  /** Construct the sequence. */
  public A091611() {
    super(1, new A091604(), 1, n -> new int[] {n, 1});
  }
}
