package irvine.oeis.a273;

import irvine.oeis.HeapCounts;
import irvine.oeis.LambdaSequence;

/**
 * A273732 Number of permutations of n elements divided by the number of quaternary heaps on n+1 elements.
 * @author Gregory Morse
 */
public class A273732 extends LambdaSequence {

  /** Construct the sequence. */
  public A273732() {
    super(0, n -> HeapCounts.quotient(n.intValue(), 4));
  }
}
