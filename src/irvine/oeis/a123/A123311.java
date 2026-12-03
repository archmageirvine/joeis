package irvine.oeis.a123;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A123311 Central terms of triangle A123305.
 * @author Gregory Morse
 */
public class A123311 extends TriangleSelector {

  /** Construct the sequence. */
  public A123311() {
    super(0, new A123305(), 0, n -> new int[] {2 * n, n});
  }
}
