package irvine.oeis.a273;

import irvine.oeis.HeapCounts;
import irvine.oeis.LambdaSequence;

/**
 * A273738 Number of permutations of n elements divided by the number of 10-ary heaps on n+1 elements.
 * @author Gregory Morse
 */
public class A273738 extends LambdaSequence {

  /** Construct the sequence. */
  public A273738() {
    super(0, n -> HeapCounts.quotient(n.intValue(), 10));
  }
}
