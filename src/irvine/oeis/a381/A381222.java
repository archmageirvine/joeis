package irvine.oeis.a381;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A381222 Smallest number missing from A381019 after A381019(n) has been found.
 * @author Gregory Morse
 */
public class A381222 extends AbstractSequence {

  /** Construct the sequence. */
  public A381222() {
    super(1);
  }

  private final A381019 mA = new A381019();
  @Override
  public Z next() {
    mA.next();
    return mA.leastUnused();
  }
}
