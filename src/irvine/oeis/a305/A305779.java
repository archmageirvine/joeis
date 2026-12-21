package irvine.oeis.a305;

import irvine.oeis.a274.A274581;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A305779 Number of set partitions of [n] with alternating parity of elements and exactly five blocks.
 * @author Gregory Morse
 */
public class A305779 extends TriangleSelector {

  /** Construct the sequence. */
  public A305779() {
    super(5, new A274581(5), 0, n -> new int[] {n, 5});
  }
}
