package irvine.oeis.a363;

import irvine.math.z.Z;

/**
 * A363495 Number of partitions of [2n+1] having exactly n parity changes within their blocks.
 * @author Gregory Morse
 */
public class A363495 extends A363493 {

  private int mN;

  @Override
  public Z next() {
    nextRow();
    return nextRow()[mN++];
  }
}
