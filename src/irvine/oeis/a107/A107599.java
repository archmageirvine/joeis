package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A107599 a(n) = 0,1,2 (resp.) if (1/2)[prime(n-1)+prime(n+1)] is less than, equal to or greater than prime(n) (resp.).
 * @author Gregory Morse
 */
public class A107599 extends LambdaSequence {

  /** Construct the sequence. */
  public A107599() {
    super(2, n ->
      (new Q(Functions.PRIME.z(Z.valueOf(n).subtract(1)).add(Functions.PRIME.z(Z.valueOf(n).add(1))), 2)
        .compareTo(new Q(Functions.PRIME.z(n))) < 0) ? Z.ZERO : (new Q(Functions.PRIME.z(Z.valueOf(n)
        .subtract(1)).add(Functions.PRIME.z(Z.valueOf(n).add(1))),
        2).equals(new Q(Functions.PRIME.z(n))) ? Z.ONE : Z.TWO));
  }
}
