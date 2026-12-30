package irvine.oeis.a082;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002893;
import irvine.oeis.a084.A084771;

/**
 * A082677 Arises from a social choice theory problem. Sequence is a transformation of the number of non-transitive quasitransitive distinct profiles with 3 alternatives and strict individual preferences.
 * @author Gregory Morse
 */
public class A082677 extends Sequence1 {

  private final Sequence mDoubleTie = new A084771().skip();
  private final Sequence mTripleTie = new A002893().skip();

  @Override
  public Z next() {
    return mDoubleTie.next().subtract(mTripleTie.next()).divide2();
  }
}
