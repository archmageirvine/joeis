package irvine.oeis.a273;

import irvine.oeis.HeapCounts;
import irvine.oeis.triangle.LambdaArray;

/**
 * A273693 Number A(n,k) of k-ary heaps on n elements; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A273693 extends LambdaArray {

  /** Construct the sequence. */
  public A273693() {
    super(0, HeapCounts::count);
  }
}
