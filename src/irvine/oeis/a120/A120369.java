package irvine.oeis.a120;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A120369 a(n) = smallest value of k such that n*k^(1/n) &gt;= (n+1)*k^(1/(n+1)).
 * @author Gregory Morse
 */
public class A120369 extends LambdaSequence {

  /** Construct the sequence. */
  public A120369() {
    super(1, n ->
      new Q(Z.valueOf(n).add(1), n).pow(Z.valueOf(n).add(1).multiply(n).longValueExact()).ceiling());
  }
}
