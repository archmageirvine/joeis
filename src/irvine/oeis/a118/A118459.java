package irvine.oeis.a118;

import irvine.math.z.Z;

/**
 * A118459 Lengths of partitions into distinct parts in Mathematica order.
 * @author Gregory Morse
 */
public class A118459 extends A118462 {

  @Override
  public Z next() {
    return Z.valueOf(nextPartition(true).bitCount());
  }
}
