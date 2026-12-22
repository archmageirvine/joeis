package irvine.oeis.a285;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A285851 Denominator of the ratio of alternate consecutive prime gaps: Denominator((prime(n + 3) - prime(n + 2))/(prime(n + 1) - prime(n))).
 * @author Gregory Morse
 */
public class A285851 extends LambdaSequence {

  /** Construct the sequence. */
  public A285851() {
    super(1, n ->
      new Q(Functions.PRIME.z(Z.valueOf(n).add(3)).subtract(Functions.PRIME.z(Z.valueOf(n).add(2))),
        Functions.PRIME.z(Z.valueOf(n).add(1)).subtract(Functions.PRIME.z(n))).den());
  }
}
