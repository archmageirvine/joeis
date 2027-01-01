package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A261365 Prime-numbered rows of Pascal's triangle.
 * @author Gregory Morse
 */
public class A261365 extends Sequence1 {

  private long mN;
  private long mP;
  private long mK;

  @Override
  public Z next() {
    if (++mK > mP) {
      mP = Functions.PRIME.l(++mN);
      mK = 0;
    }
    return Binomial.binomial(mP, mK);
  }
}
