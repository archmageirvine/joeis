package irvine.oeis.a126;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A126461 Column 0 of triangle A126460; equals the number of subpartitions of the partition {(k^2 + 3*k - 4)*k/6, k&gt;=0}.
 * k&gt;=0}.
 * @author Gregory Morse
 */
public class A126461 extends TriangleSelector {

  /** Construct the sequence. */
  public A126461() {
    super(0, new A126460(), 0, n -> new int[] {n, 0});
  }
}
