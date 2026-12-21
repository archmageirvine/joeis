package irvine.oeis.a305;

import irvine.oeis.a274.A274581;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A305784 Number of set partitions of [n] with alternating parity of elements and exactly ten blocks.
 * @author Gregory Morse
 */
public class A305784 extends TriangleSelector {

  /** Construct the sequence. */
  public A305784() {
    super(10, new A274581(10), 0, n -> new int[] {n, 10});
  }
}
