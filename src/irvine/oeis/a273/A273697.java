package irvine.oeis.a273;

import irvine.oeis.HeapCounts;
import irvine.oeis.LambdaSequence;

/**
 * A273697 Number of 10-ary heaps on n elements.
 * @author Gregory Morse
 */
public class A273697 extends LambdaSequence {

  /** Construct the sequence. */
  public A273697() {
    super(0, n -> HeapCounts.count(n.intValue(), 10));
  }
}
