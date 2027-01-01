package irvine.oeis.a261;

import irvine.math.z.Z;
import irvine.oeis.a003.A003586;
import irvine.oeis.a007.A007335;

/**
 * A261255 Where MU-numbers (cf. A007335) occur in A003586 (3-smooth numbers).
 * @author Gregory Morse
 */
public class A261255 extends A003586 {

  private final A007335 mMu = new A007335();
  private long mIndex;

  @Override
  public Z next() {
    final Z target = mMu.next();
    do {
      ++mIndex;
    } while (!super.next().equals(target));
    return Z.valueOf(mIndex);
  }
}
