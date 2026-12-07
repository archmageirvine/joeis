package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.oeis.BoundedPartSizePartitions;

/**
 * A368868 Number of partitions of n into odd parts not greater than sqrt(n).
 * @author Gregory Morse
 */
public class A368868 extends BoundedPartSizePartitions {

  /** Construct the sequence. */
  public A368868() {
    super(0, Functions.SQRT::i, p -> (p & 1) == 1, true);
  }
}
