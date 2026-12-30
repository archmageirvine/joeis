package irvine.oeis.a337;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A337328 Number of pairs of squarefree divisors of n, (d1,d2), such that d1 &lt;= d2.
 * @author Gregory Morse
 */
public class A337328 extends LambdaSequence {

  /** Construct the sequence. */
  public A337328() {
    super(1, n -> Functions.TRIANGULAR.z(Z.ONE.shiftLeft(Functions.OMEGA.i(n))));
  }
}
