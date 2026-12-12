package irvine.oeis.a103;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A103995 First column of triangle A103910.
 * @author Gregory Morse
 */
public class A103995 extends TriangleSelector {

  /** Construct the sequence. */
  public A103995() {
    super(1, new A103910(), 0, n -> new int[] {n - 1, 0});
  }
}
