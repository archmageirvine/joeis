package irvine.oeis.a305;

import irvine.oeis.a274.A274581;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A305782 Number of set partitions of [n] with alternating parity of elements and exactly eight blocks.
 * @author Gregory Morse
 */
public class A305782 extends TriangleSelector {

  /** Construct the sequence. */
  public A305782() {
    super(8, new A274581(8), 0, n -> new int[] {n, 8});
  }
}
