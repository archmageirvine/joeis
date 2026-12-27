package irvine.oeis.a403;

import irvine.math.z.Z;

/**
 * A403985 Number of integer partitions of n in which each part multiplied by its multiplicity is a perfect square.
 * @author Gregory Morse
 */
public class A403985 extends A403988 {

  @Override
  protected boolean accept(final int part, final int copies) {
    return Z.valueOf((long) part * copies).isSquare();
  }
}
