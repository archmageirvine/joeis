package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A353710 Smallest missing number when A353709(n) is being calculated.
 * @author Gregory Morse
 */
public class A353710 extends Sequence0 {

  private final A353709 mSeq = new A353709();

  @Override
  public Z next() {
    final Z missing = mSeq.leastUnused();
    mSeq.next();
    return missing;
  }
}
