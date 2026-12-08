package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a090.A090252;

/**
 * A354164 Indices of nonprimes in A090252.
 * @author Gregory Morse
 */
public class A354164 extends AbstractSequence {

  /** Construct the sequence. */
  public A354164() {
    super(1);
  }

  private final A090252 mA = new A090252();
  private long mIndex = 0;
  @Override
  public Z next() {
    do {
      ++mIndex;
      mA.next();
    } while (mA.isPrimeTerm());
    return Z.valueOf(mIndex);
  }
}
