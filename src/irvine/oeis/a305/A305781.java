package irvine.oeis.a305;

import irvine.oeis.a274.A274581;
import irvine.oeis.triangle.TriangleSelector;

/**
 * A305781 Number of set partitions of [n] with alternating parity of elements and exactly seven blocks.
 * @author Gregory Morse
 */
public class A305781 extends TriangleSelector {

  /** Construct the sequence. */
  public A305781() {
    super(7, new A274581(7), 0, n -> new int[] {n, 7});
  }
}
