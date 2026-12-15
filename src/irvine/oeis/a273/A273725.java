package irvine.oeis.a273;

import irvine.oeis.HeapCounts;
import irvine.oeis.LambdaSequence;

/**
 * A273725 Number of quaternary heaps on n levels (i.e., of (4^n-1)/3 elements).
 * @author Gregory Morse
 */
public class A273725 extends LambdaSequence {

  /** Construct the sequence. */
  public A273725() {
    super(0, n -> HeapCounts.levels(n.intValue(), 4));
  }
}
