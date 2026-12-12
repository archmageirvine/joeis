package irvine.oeis.a178;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A178536 First column of A178535.
 * @author Gregory Morse
 */
public class A178536 extends TriangleSelector {

  /** Construct the sequence. */
  public A178536() {
    super(1, new A178535(), 0, n -> new int[] {n - 1, 0});
  }
}
