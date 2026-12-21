package irvine.oeis.a274;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A274875 Number of set partitions of [2n] into exactly n blocks such that all odd elements are in blocks with an odd index and all even elements are in blocks with an even index.
 * @author Gregory Morse
 */
public class A274875 extends TriangleSelector {

  /** Construct the sequence. */
  public A274875() {
    super(0, new A274537(), 0, n -> new int[] {2 * n, n});
  }
}
