package irvine.oeis.a331;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A331980 Number of compositions (ordered partitions) of n into distinct odd parts &gt; 1.
 * @author Gregory Morse
 */
public class A331980 extends LambdaSequence {

  /** Construct the sequence. */
  public A331980() {
    super(0, new DistinctCompositionCounts().arithmetic(3, 2, 1, false));
  }
}
