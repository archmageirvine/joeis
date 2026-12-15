package irvine.oeis.a273;

import irvine.oeis.HeapCounts;
import irvine.oeis.LambdaSequence;

/**
 * A273723 Number of ternary heaps on n levels (i.e., of (3^n-1)/2 elements).
 * @author Gregory Morse
 */
public class A273723 extends LambdaSequence {

  /** Construct the sequence. */
  public A273723() {
    super(0, n -> HeapCounts.levels(n.intValue(), 3));
  }
}
