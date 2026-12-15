package irvine.oeis.a273;

import irvine.oeis.HeapCounts;
import irvine.oeis.LambdaSequence;

/**
 * A273735 Number of permutations of n elements divided by the number of 7-ary heaps on n+1 elements.
 * @author Gregory Morse
 */
public class A273735 extends LambdaSequence {

  /** Construct the sequence. */
  public A273735() {
    super(0, n -> HeapCounts.quotient(n.intValue(), 7));
  }
}
