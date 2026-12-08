package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.a373.A373390;

/**
 * A372079 Smallest missing number just before A373390(n) is computed.
 * @author Gregory Morse
 */
public class A372079 extends AbstractSequence {

  /** Construct the sequence. */
  public A372079() {
    super(1);
  }

  private final A373390 mA = new A373390();
  @Override
  public Z next() {
    final Z missing = mA.leastUnused();
    mA.next();
    return missing;
  }
}
