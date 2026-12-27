package irvine.oeis.a136;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A136229 Column 1 of triangle A136228; also equals column 3 of square array A136217.
 * @author Gregory Morse
 */
public class A136229 extends TriangleSelector {

  /** Construct the sequence. */
  public A136229() {
    super(new A136228(), 0, n -> new int[] {n + 1, 1});
  }
}
