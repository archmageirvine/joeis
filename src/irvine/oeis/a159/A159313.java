package irvine.oeis.a159;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A159313 G.f.: 1/Product_{n&gt;=1} (1 - a(n)*x^n/n!) = Sum_{n&gt;=0} (n+1)^(n-1)*x^n/n!.
 * @author Gregory Morse
 */
public class A159313 extends InversePowerProduct {

  /** Construct the sequence. */
  public A159313() {
    super(Series.createEgf(new LambdaSequence(n -> n == 0 ? Z.ONE : Z.valueOf(n + 1).pow(n - 1))), true, InversePowerProduct::egf);
  }
}
