package irvine.oeis.a324;

import irvine.oeis.HeapInversions;

/**
 * A324075 Number of defective (binary) heaps on n elements having one half of their ancestor-successor pairs (rounded down) distorted.
 * @author Gregory Morse
 */
public class A324075 extends HeapInversions {

  /** Construct the sequence. */
  public A324075() {
    super(row -> row[(row.length - 1) / 2]);
  }
}
