package irvine.oeis.a091;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A091612 Column 1 of triangle A091603.
 * @author Gregory Morse
 */
public class A091612 extends TriangleSelector {

  /** Construct the sequence. */
  public A091612() {
    super(1, new A091603(), 1, n -> new int[] {n, 1});
  }
}
