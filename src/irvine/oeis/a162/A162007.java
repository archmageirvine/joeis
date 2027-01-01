package irvine.oeis.a162;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A162007 Third left hand column of the EG1 triangle A162005.
 * @author Gregory Morse
 */
public class A162007 extends TriangleSelector {

  /** Construct the sequence. */
  public A162007() {
    super(3, new A162005(), 1, n -> new int[] {n, 3});
  }
}
