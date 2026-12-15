package irvine.oeis.a273;

import irvine.oeis.HeapCounts;
import irvine.oeis.LambdaSequence;

/**
 * A273694 Number of 7-ary heaps on n elements.
 * @author Gregory Morse
 */
public class A273694 extends LambdaSequence {

  /** Construct the sequence. */
  public A273694() {
    super(0, n -> HeapCounts.count(n.intValue(), 7));
  }
}
