package irvine.oeis.a273;

import irvine.oeis.HeapCounts;
import irvine.oeis.triangle.LambdaArray;

/**
 * A273730 Square array read by antidiagonals: A(n,k) = number of permutations of n elements divided by the number of k-ary heaps on n+1 elements, n&gt;=0, k&gt;=1.
 * @author Gregory Morse
 */
public class A273730 extends LambdaArray {

  /** Construct the sequence. */
  public A273730() {
    super(0, (n, k) -> HeapCounts.quotient(n, k + 1));
  }
}
