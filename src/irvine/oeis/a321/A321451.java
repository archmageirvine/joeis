package irvine.oeis.a321;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A321451 Number of integer partitions of n that cannot be partitioned into two or more blocks with equal sums.
 * @author Gregory Morse
 */
public class A321451 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A321451() {
    super(0, new A321452(), (n, k) -> Functions.PARTITIONS.z(n).subtract(k));
  }
}
