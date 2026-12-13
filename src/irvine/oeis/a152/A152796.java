package irvine.oeis.a152;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A152796
 * @author Gregory Morse
 */
public class A152796 extends TriangleSelector {

  /** Construct the sequence. */
  public A152796() {
    super(0, new A152795(), 0, n -> new int[] {n + 1, 1});
  }
}
