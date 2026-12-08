package irvine.oeis.a210;

import irvine.oeis.PartDivisorPartitions;

/**
 * A210442 Number of partitions of n into proper divisors of n, cf. A027751.
 * @author Gregory Morse
 */
public class A210442 extends PartDivisorPartitions {

  /** Construct the sequence. */
  public A210442() {
    super(0, (n, d) -> d < n, Multiplicity.UNRESTRICTED);
  }
}
