package irvine.oeis.a317;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a103.A103269;

/**
 * A317197
 * @author Gregory Morse
 */
public class A317197 extends Sequence1 {

  private final A103269 mSeq = new A103269();
  private String mWord = "";

  @Override
  public Z next() {
    mWord = mSeq.next() + mWord;
    return new Z(mWord);
  }
}
