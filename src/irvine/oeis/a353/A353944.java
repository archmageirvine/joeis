package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A353944 Product_{n&gt;=1} 1 / (1 - a(n)*x^n) = Sum_{n&gt;=0} Bell(n)*x^n, where Bell = A000110.
 * @author Gregory Morse
 */
public class A353944 extends InversePowerProduct {

  /** Construct the sequence. */
  public A353944() {
    super(Series.create(new LambdaSequence(n -> n == 0 ? Z.ONE : Functions.BELL.z(n))), true, (n, q) -> integer(q));
  }
}
