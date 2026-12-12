package irvine.oeis.a158;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A158094 G.f. Product_{n&gt;=1} (1 + a(n)*x^n) = Sum_{n&gt;=0} n!*x^n.
 * @author Gregory Morse
 */
public class A158094 extends InversePowerProduct {

  /** Construct the sequence. */
  public A158094() {
    super(Series.create(new LambdaSequence(Functions.FACTORIAL::z)), false, (n, q) -> integer(q));
  }
}
