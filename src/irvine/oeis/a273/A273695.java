package irvine.oeis.a273;

import irvine.oeis.HeapCounts;
import irvine.oeis.LambdaSequence;

/**
 * A273695 Number of 8-ary heaps on n elements.
 * @author Gregory Morse
 */
public class A273695 extends LambdaSequence {

  /** Construct the sequence. */
  public A273695() {
    super(0, n -> HeapCounts.count(n.intValue(), 8));
  }
}
