package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.oeis.PartDivisorPartitions;

/**
 * A349542 Number of partitions of n into distinct unitary divisors of n.
 * @author Gregory Morse
 */
public class A349542 extends PartDivisorPartitions {

  /** Construct the sequence. */
  public A349542() {
    super(0, (n, d) -> Functions.GCD.i(d, n / d) == 1, Multiplicity.DISTINCT);
  }
}
