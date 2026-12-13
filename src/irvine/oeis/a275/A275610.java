package irvine.oeis.a275;

import irvine.math.z.Z;

/**
 * A275610 Hexagonal spiral constructed on the nodes of the triangular net in which every 1 of A275606 is replaced with the least positive integer not yet in the sequence.
 * @author Gregory Morse
 */
public class A275610 extends A275606 {

  private long mCount = 0;

  @Override
  public Z next() {
    return super.next().isZero() ? Z.ZERO : Z.valueOf(++mCount);
  }
}
