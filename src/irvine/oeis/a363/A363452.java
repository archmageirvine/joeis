package irvine.oeis.a363;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LabelledBlockCount;

/**
 * A363452 Total number of blocks containing only odd elements in all partitions of [n].
 * @author Gregory Morse
 */
public class A363452 extends LambdaSequence {

  /** Construct the sequence. */
  public A363452() {
    super(0, n -> LabelledBlockCount.count(n, (n + 1) / 2, 1, 1));
  }
}
