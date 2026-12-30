package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a004.A004601;

/**
 * A373307 Binary digits of Pi selected by stepping forward d+1 places at digit d, i.e., by skipping the next d places.
 * @author Gregory Morse
 */
public class A373307 extends Sequence1 {

  private final A004601 mPi = new A004601();

  @Override
  public Z next() {
    final Z d = mPi.next();
    mPi.skip(d.longValue());
    return d;
  }
}
