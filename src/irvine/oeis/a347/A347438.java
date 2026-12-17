package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001055;

/**
 * A347438 Number of unordered factorizations of n with alternating product 1.
 * @author Gregory Morse
 */
public class A347438 extends Sequence1 {

  private final A001055 mPartitions = new A001055();
  private long mN = 0;

  @Override
  public Z next() {
    // Equality requires equal adjacent pairs, hence a factorization of the square root.
    return Z.valueOf(++mN).isSquare() ? mPartitions.next() : Z.ZERO;
  }
}
