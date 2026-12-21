package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.a290.A290383;

/**
 * A363589 Number of partitions of [2n+1] such that the largest element of each block is odd.
 * @author Gregory Morse
 */
public class A363589 extends A290383 {

  @Override
  public Z next() {
    // Reversal on [2n+1] preserves parity and exchanges maxima and minima.
    super.next();
    return super.next();
  }
}
