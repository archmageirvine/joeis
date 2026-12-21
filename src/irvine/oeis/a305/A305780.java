package irvine.oeis.a305;

import irvine.oeis.a274.A274581;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A305780 Number of set partitions of [n] with alternating parity of elements and exactly six blocks.
 * @author Gregory Morse
 */
public class A305780 extends TriangleSelector {

  /** Construct the sequence. */
  public A305780() {
    super(6, new A274581(6), 0, n -> new int[] {n, 6});
  }
}
