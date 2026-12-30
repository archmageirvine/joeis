package irvine.oeis.a082;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002893;
import irvine.oeis.a084.A084771;

/**
 * A082678 Arises from a social choice theory problem. Sequence is a transformation of the number of non-transitive non-quasitransitive acyclic distinct profiles with 3 alternatives and strict individual preferences.
 * @author Gregory Morse
 */
public class A082678 extends Sequence1 {

  private final Sequence mDoubleTie = new A084771().skip();
  private final Sequence mTripleTie = new A002893().skip();
  private Z mPower = Z.ONE;

  @Override
  public Z next() {
    // Given one tie, inclusion-exclusion on the three equalities
    // between corresponding counts in two trinomial samples.
    mPower = mPower.multiply(9);
    return mPower.subtract(mDoubleTie.next().multiply(3)).add(mTripleTie.next().multiply2()).divide(12);
  }
}
