package irvine.oeis.a363;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LabelledBlockCount;

/**
 * A363453 Total number of blocks containing only even elements in all partitions of [n].
 * @author Gregory Morse
 */
public class A363453 extends LambdaSequence {

  /** Construct the sequence. */
  public A363453() {
    super(0, n -> LabelledBlockCount.count(n, n / 2, 1, 1));
  }
}
