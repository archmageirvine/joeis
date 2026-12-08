package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a090.A090252;

/**
 * A354166 Number of nonprimes among first n terms of A090252.
 * @author Gregory Morse
 */
public class A354166 extends AbstractSequence {

  /** Construct the sequence. */
  public A354166() {
    super(1);
  }

  private final A090252 mA = new A090252();
  private long mCount = 0;
  @Override
  public Z next() {
    mA.next();
    if (!mA.isPrimeTerm()) {
      ++mCount;
    }
    return Z.valueOf(mCount);
  }
}
