package irvine.oeis.a273;

import irvine.oeis.HeapCounts;
import irvine.oeis.LambdaSequence;

/**
 * A273733 Number of permutations of n elements divided by the number of 5-ary heaps on n+1 elements.
 * @author Gregory Morse
 */
public class A273733 extends LambdaSequence {

  /** Construct the sequence. */
  public A273733() {
    super(0, n -> HeapCounts.quotient(n.intValue(), 5));
  }
}
