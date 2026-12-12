package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BinomialPowerInverse;

/**
 * A353160 Product_{n&gt;=1} (1 + x^n)^a(n) = 1 + Sum_{n&gt;=1} prime(n+1) * x^n.
 * @author Gregory Morse
 */
public class A353160 extends BinomialPowerInverse {

  /** Construct the sequence. */
  public A353160() {
    super(Series.create(new LambdaSequence(n -> n == 0 ? Z.ONE : Functions.PRIME.z(n + 1))), true, 0);
  }
}
