package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A354775 Indices where A354169 is the sum of two consecutive powers of 2.
 * @author Gregory Morse
 */
public class A354775 extends AbstractSequence {

  /** Construct the sequence. */
  public A354775() {
    super(1);
  }

  private final A354169 mA = new A354169();
  private long mN = -1;
  @Override
  public Z next() {
    do {
      ++mN;
      mA.advance();
    } while (mA.highBit() - mA.lowBit() != 1);
    return Z.valueOf(mN);
  }
}
