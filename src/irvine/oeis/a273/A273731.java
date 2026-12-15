package irvine.oeis.a273;

import irvine.oeis.HeapCounts;
import irvine.oeis.LambdaSequence;

/**
 * A273731 Number of permutations of n elements divided by the number of ternary heaps on n+1 elements.
 * @author Gregory Morse
 */
public class A273731 extends LambdaSequence {

  /** Construct the sequence. */
  public A273731() {
    super(0, n -> HeapCounts.quotient(n.intValue(), 3));
  }
}
