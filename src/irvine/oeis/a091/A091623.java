package irvine.oeis.a091;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A091623 Column 1 of triangle A091614.
 * @author Gregory Morse
 */
public class A091623 extends TriangleSelector {

  /** Construct the sequence. */
  public A091623() {
    super(1, new A091614(), 1, n -> new int[] {n, 1});
  }
}
