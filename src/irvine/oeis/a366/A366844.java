package irvine.oeis.a366;

import irvine.math.z.Z;
import irvine.oeis.PrimitiveOddPartitions;
import irvine.oeis.a000.A000700;

/**
 * A366844 Number of strict integer partitions of n into odd relatively prime parts.
 * @author Gregory Morse
 */
public class A366844 extends PrimitiveOddPartitions {

  /** Construct the sequence. */
  public A366844() {
    super(new A000700(), true, Z.ZERO);
  }
}
