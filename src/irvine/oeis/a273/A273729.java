package irvine.oeis.a273;

import irvine.oeis.HeapCounts;
import irvine.oeis.LambdaSequence;

/**
 * A273729 Number of n-ary heaps on n levels (i.e., of A023037(n) elements).
 * @author Gregory Morse
 */
public class A273729 extends LambdaSequence {

  /** Construct the sequence. */
  public A273729() {
    super(0, n -> HeapCounts.levels(n.intValue(), n.intValue()));
  }
}
