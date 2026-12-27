package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a294.A294902;

/**
 * A321517 Numbers k such that A294902(k) != A321516(k).
 * @author Gregory Morse
 */
public class A321517 extends Sequence1 {

  private final A294902 mA = new A294902();
  private final A321516 mB = new A321516();
  private long mN = 0;

  @Override
  public Z next() {
    do {
      ++mN;
    } while (mA.next().equals(mB.next()));
    return Z.valueOf(mN);
  }
}
