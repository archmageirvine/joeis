package irvine.oeis.a373;

import irvine.oeis.BinaryHeapLabels;
import irvine.oeis.triangle.LambdaArray;

/**
 * A373449 Number A(n,k) of (binary) heaps of length n whose element set is a subset of [k]; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A373449 extends LambdaArray {

  /** Construct the sequence. */
  public A373449() {
    super(0, new BinaryHeapLabels()::get);
  }
}
