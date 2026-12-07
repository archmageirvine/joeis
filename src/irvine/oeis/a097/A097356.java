package irvine.oeis.a097;

import irvine.math.function.Functions;
import irvine.oeis.BoundedPartSizePartitions;

/**
 * A097356 Number of partitions of n into parts not greater than sqrt(n).
 * @author Gregory Morse
 */
public class A097356 extends BoundedPartSizePartitions {

  /** Construct the sequence. */
  public A097356() {
    super(0, Functions.SQRT::i, p -> true, true);
  }
}
