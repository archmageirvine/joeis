package irvine.oeis.a169;

import irvine.math.z.Z;
import irvine.oeis.base.CarrylessPrimeSequence;

/**
 * A169906 Carryless products 2*A169887, sorted and duplicates removed.
 * @author Gregory Morse
 */
public class A169906 extends CarrylessPrimeSequence {

  private int mUnits = 0;

  /** Construct the sequence. */
  public A169906() {
    super(Type.EVEN);
  }

  @Override
  public Z next() {
    // Doubling an f-type prime gives a nonzero even constant.
    return mUnits < 4 ? Z.valueOf(2L * ++mUnits) : super.next();
  }
}
