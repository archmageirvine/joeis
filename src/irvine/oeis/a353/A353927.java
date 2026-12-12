package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialPowerInverse;

/**
 * A353927 Product_{n&gt;=1} (1 + x^n)^a(n) = 1 + Sum_{n&gt;=1} mu(n)*x^n, where mu = A008683.
 * @author Gregory Morse
 */
public class A353927 extends BinomialPowerInverse {

  /** Construct the sequence. */
  public A353927() {
    super(Series.create(new LambdaSequence(n -> n == 0 ? Z.ONE : Functions.MOBIUS.z(n))), true, 0);
  }
}
