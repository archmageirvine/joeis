package irvine.oeis.a278;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A278713 Numerators of (n-1)*(n-3)/(6*(2*n-1)); equivalently, numerators of Dedekind sum s(2,2*n-1).
 * @author Gregory Morse
 */
public class A278713 extends LambdaSequence {

  /** Construct the sequence. */
  public A278713() {
    super(1, n ->
      new Q(Z.valueOf(n).subtract(1).multiply(Z.valueOf(n).subtract(3)), Z.valueOf(12).multiply(n)
        .subtract(6)).num());
  }
}
