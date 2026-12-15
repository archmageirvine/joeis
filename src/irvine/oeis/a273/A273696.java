package irvine.oeis.a273;

import irvine.oeis.HeapCounts;
import irvine.oeis.LambdaSequence;

/**
 * A273696 Number of 9-ary heaps on n elements.
 * @author Gregory Morse
 */
public class A273696 extends LambdaSequence {

  /** Construct the sequence. */
  public A273696() {
    super(0, n -> HeapCounts.count(n.intValue(), 9));
  }
}
