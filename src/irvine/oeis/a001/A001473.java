package irvine.oeis.a001;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.gf.EgfSequence;

/**
 * A001473 Number of degree-n permutations of order exactly 4.
 * @author Sean A. Irvine
 */
public class A001473 extends Sequence1 {

  private final EgfSequence mSeq = new EgfSequence(1, "exp(x+x^2/2+x^4/4)-exp(x+x^2/2)");

  @Override
  public Z next() {
    return mSeq.next();
  }
}
