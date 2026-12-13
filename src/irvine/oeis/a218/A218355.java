package irvine.oeis.a218;

import irvine.oeis.LambdaSequence;
import irvine.oeis.OddGapPartitionCounts;

/**
 * A218355
 * @author Gregory Morse
 */
public class A218355 extends LambdaSequence {

  /** Construct the sequence. */
  public A218355() {
    super(0, new OddGapPartitionCounts(2)::a);
  }
}
