package irvine.oeis.a102;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LabelledBlockCount;

/**
 * A102287 Total number of even blocks in all partitions of n-set.
 * @author Gregory Morse
 */
public class A102287 extends LambdaSequence {

  /** Construct the sequence. */
  public A102287() {
    super(1, n -> LabelledBlockCount.count(n, n, 2, 2));
  }
}
