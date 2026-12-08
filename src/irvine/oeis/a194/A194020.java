package irvine.oeis.a194;

import irvine.math.function.Functions;
import irvine.oeis.BoundedPartSizePartitions;

/**
 * A194020 Number of partitions of n into parts not less than the integer part of the square root of n.
 * @author Gregory Morse
 */
public class A194020 extends BoundedPartSizePartitions {

  /** Construct the sequence. */
  public A194020() {
    super(0, Functions.SQRT::i, p -> true, false);
  }
}
