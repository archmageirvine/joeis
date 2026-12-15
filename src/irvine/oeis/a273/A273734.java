package irvine.oeis.a273;

import irvine.oeis.HeapCounts;
import irvine.oeis.LambdaSequence;

/**
 * A273734 Number of permutations of n elements divided by the number of 6-ary heaps on n+1 elements.
 * @author Gregory Morse
 */
public class A273734 extends LambdaSequence {

  /** Construct the sequence. */
  public A273734() {
    super(0, n -> HeapCounts.quotient(n.intValue(), 6));
  }
}
