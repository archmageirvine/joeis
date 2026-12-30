package irvine.oeis.a286;

import irvine.oeis.a274.A274650;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A286295 The right edge of the triangle in A274650.
 * @author Gregory Morse
 */
public class A286295 extends TriangleSelector {

  /** Construct the sequence. */
  public A286295() {
    super(0, new A274650(), 0, n -> new int[] {n, n});
  }
}
