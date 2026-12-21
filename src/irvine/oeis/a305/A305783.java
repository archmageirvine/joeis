package irvine.oeis.a305;

import irvine.oeis.a274.A274581;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A305783 Number of set partitions of [n] with alternating parity of elements and exactly nine blocks.
 * @author Gregory Morse
 */
public class A305783 extends TriangleSelector {

  /** Construct the sequence. */
  public A305783() {
    super(9, new A274581(9), 0, n -> new int[] {n, 9});
  }
}
