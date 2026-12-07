package irvine.oeis.a097;

import irvine.math.function.Functions;
import irvine.oeis.BoundedPartSizePartitions;

/**
 * A097359 a(n) is the number of partitions of n into parts not greater than A020639(n).
 * @author Gregory Morse
 */
public class A097359 extends BoundedPartSizePartitions {

  /** Construct the sequence. */
  public A097359() {
    super(1, n -> n == 0 ? 0 : Functions.LPF.i(n), p -> true, true);
  }
}
