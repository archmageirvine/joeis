package irvine.oeis.a273;

import irvine.oeis.HeapCounts;
import irvine.oeis.triangle.LambdaArray;

/**
 * A273712 Number A(n,k) of k-ary heaps on n levels; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A273712 extends LambdaArray {

  /** Construct the sequence. */
  public A273712() {
    super(0, HeapCounts::levels);
  }
}
