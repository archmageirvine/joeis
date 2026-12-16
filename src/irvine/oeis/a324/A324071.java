package irvine.oeis.a324;

import irvine.oeis.HeapInversions;

/**
 * A324071 Number of defective (binary) heaps on n elements where ten ancestor-successor pairs do not have the correct order.
 * @author Gregory Morse
 */
public class A324071 extends HeapInversions {

  /** Construct the sequence. */
  public A324071() {
    super(10);
  }
}
