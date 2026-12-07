package irvine.oeis.a098;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * A098551 Inverse of A098550.
 * @author Gregory Morse
 */
public class A098551 extends AbstractSequence {

  /** Construct the sequence. */
  public A098551() {
    super(1);
  }

  private final Sequence mA = new A098550();
  private final Map<Z, Z> mPositions = new HashMap<>();
  private Z mN = Z.ZERO;
  private Z mPosition = Z.ZERO;
  @Override
  public Z next() {
    mN = mN.add(1);
    while (!mPositions.containsKey(mN)) {
      mPosition = mPosition.add(1);
      mPositions.put(mA.next(), mPosition);
    }
    return mPositions.remove(mN);
  }
}
