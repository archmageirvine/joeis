package irvine.oeis.a152;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A152296 Let f(M,N)=2^(-M)*sum_{i=0..N} {(-1)^{i}M!N!(2M-2i)!}/{i!(M-i)!(N-i)!6^{N-i}}; then a(n) = f(3n,n).
 * @author Gregory Morse
 */
public class A152296 extends LambdaSequence {

  /** Construct the sequence. */
  public A152296() {
    super(0, A152296::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(new Q(Z.TWO)
      .pow(Z.valueOf(3).negate()
      .multiply(Z.valueOf(n)).longValueExact())
      .multiply(Rationals.SINGLETON.sum(0, n, d ->
      new Q(Z.NEG_ONE.pow(d)
      .multiply(Functions.FACTORIAL.z(3 * n))
      .multiply(Functions.FACTORIAL.z(n))
      .multiply(Functions.FACTORIAL.z((6 * n) - (2 * d))))
      .divide(new Q(Functions.FACTORIAL.z(d)
      .multiply(Functions.FACTORIAL.z((3 * n) - d))
      .multiply(Functions.FACTORIAL.z(n - d)))
      .multiply(new Q(Z.valueOf(6))
      .pow(n - d))))));
  }
}
