package irvine.oeis.a162;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A162006 Second left hand column of the EG1 triangle A162005.
 * @author Gregory Morse
 */
public class A162006 extends TriangleSelector {

  /** Construct the sequence. */
  public A162006() {
    super(2, new A162005(), 1, n -> new int[] {n, 2});
  }
}
