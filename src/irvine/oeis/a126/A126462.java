package irvine.oeis.a126;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A126462 Column 2 of triangle A126460; equals the number of subpartitions of the partition {(k^2 + 9*k + 20)*k/6, k&gt;=0}.
 * k&gt;=0}.
 * @author Gregory Morse
 */
public class A126462 extends TriangleSelector {

  /** Construct the sequence. */
  public A126462() {
    super(0, new A126460(), 0, n -> new int[] {n + 2, 2});
  }
}
