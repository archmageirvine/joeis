package irvine.oeis.a121;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A121421 Column 0 of triangle A121420.
 * @author Gregory Morse
 */
public class A121421 extends TriangleSelector {

  /** Construct the sequence. */
  public A121421() {
    super(0, new A121420(), 0, n -> new int[] {n, 0});
  }
}
