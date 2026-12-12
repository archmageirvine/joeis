package irvine.oeis.a103;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A103365 First column of triangle A103364, which equals the matrix inverse of the Narayana triangle (A001263).
 * @author Gregory Morse
 */
public class A103365 extends TriangleSelector {

  /** Construct the sequence. */
  public A103365() {
    super(1, new A103364(), 0, n -> new int[] {n - 1, 0});
  }
}
