package irvine.oeis.a103;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A103366 Second column of triangle A103364, which equals the matrix inverse of the Narayana triangle (A001263).
 * @author Gregory Morse
 */
public class A103366 extends TriangleSelector {

  /** Construct the sequence. */
  public A103366() {
    super(2, new A103364(), 0, n -> new int[] {n - 1, 1});
  }
}
