package irvine.oeis.a273;

import irvine.oeis.HeapCounts;
import irvine.oeis.LambdaSequence;

/**
 * A273736 Number of permutations of n elements divided by the number of 8-ary heaps on n+1 elements.
 * @author Gregory Morse
 */
public class A273736 extends LambdaSequence {

  /** Construct the sequence. */
  public A273736() {
    super(0, n -> HeapCounts.quotient(n.intValue(), 8));
  }
}
