package irvine.oeis.a366;

import irvine.math.z.Z;
import irvine.oeis.PrimitiveOddPartitions;
import irvine.oeis.a000.A000700;

/**
 * A366750 Number of strict integer partitions of n into odd parts with a common divisor &gt; 1.
 * @author Gregory Morse
 */
public class A366750 extends PrimitiveOddPartitions {

  /** Construct the sequence. */
  public A366750() {
    super(new A000700(), false, Z.ZERO);
  }
}
