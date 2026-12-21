package irvine.oeis.a305;

import irvine.oeis.a274.A274581;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A305785 Number of set partitions of [n] with alternating parity of elements and exactly ceiling(n/2) blocks.
 * @author Gregory Morse
 */
public class A305785 extends TriangleSelector {

  /** Construct the sequence. */
  public A305785() {
    super(0, new A274581(), 0, n -> new int[] {n, (n + 1) / 2});
  }
}
