package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.InversePowerProduct;

/**
 * A353831 Product_{n&gt;=1} (1 + a(n)*x^n) = Sum_{n&gt;=0} Bell(n)*x^n, where Bell = A000110.
 * @author Gregory Morse
 */
public class A353831 extends InversePowerProduct {

  /** Construct the sequence. */
  public A353831() {
    super(Series.create(new LambdaSequence(n -> n == 0 ? Z.ONE : Functions.BELL.z(n))), false, (n, q) -> integer(q));
  }
}
