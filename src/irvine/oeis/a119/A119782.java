package irvine.oeis.a119;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A119782 Numerator of Sum[ i^3/(n-i+1)^2, {i,1,n}].
 * @author Gregory Morse
 */
public class A119782 extends LambdaSequence {

  /** Construct the sequence. */
  public A119782() {
    super(1, n ->
      Rationals.SINGLETON.sum(1, n, i -> new Q(Z.valueOf(i).pow(3), Z.valueOf(n).subtract(i).add(1)
        .square())).num());
  }
}
