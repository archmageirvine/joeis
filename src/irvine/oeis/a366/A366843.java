package irvine.oeis.a366;

import irvine.math.z.Z;
import irvine.oeis.PrimitiveOddPartitions;
import irvine.oeis.a000.A000009;

/**
 * A366843 Number of integer partitions of n into odd, relatively prime parts.
 * @author Gregory Morse
 */
public class A366843 extends PrimitiveOddPartitions {

  /** Construct the sequence. */
  public A366843() {
    super(new A000009(), true, Z.ONE);
  }
}
