package irvine.oeis.a366;

import irvine.math.z.Z;
import irvine.oeis.PrimitiveOddPartitions;
import irvine.oeis.a000.A000009;

/**
 * A366852 Number of integer partitions of n into odd parts with a common divisor &gt; 1.
 * @author Gregory Morse
 */
public class A366852 extends PrimitiveOddPartitions {

  /** Construct the sequence. */
  public A366852() {
    super(new A000009(), false, Z.ZERO);
  }
}
