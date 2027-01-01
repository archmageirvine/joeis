package irvine.oeis.a179;

import irvine.math.ContinuedFractionUtils;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a011.A011543;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A179852 Number of terms in the simple continued fraction for (e truncated to n decimal digits).
 * @author Gregory Morse
 */
public class A179852 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A179852() {
    super(1, new A011543(), (n, v) -> Z.valueOf(ContinuedFractionUtils.continuedFraction(new Q(v, Z.TEN.pow(n - 1))).size()));
  }
}
