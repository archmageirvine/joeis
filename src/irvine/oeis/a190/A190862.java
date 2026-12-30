package irvine.oeis.a190;

import java.util.function.BiFunction;

import irvine.math.series.Series;
import irvine.math.z.Z;

/**
 * A190862 G.f. satisfies: A(x) = Product_{n&gt;=1} (1 + x^n*A(x))/(1 - x^n*A(x)).
 * @author Gregory Morse
 */
public class A190862 extends A190822 {

  /**
   * Construct the series.
   * @param weight u in the factor (1+x^k*u)/(1-x^k*u)
   */
  protected A190862(final BiFunction<Long, Series<Z>, Series<Z>> weight) {
    super((k, s) -> {
      final Series<Z> u = weight.apply(k, s);
      return RING.divide(RING.multiply(u, Z.TWO), RING.subtract(RING.one(), RING.shift(u, k)));
    });
  }

  /** Construct the sequence. */
  public A190862() {
    this((k, s) -> s);
  }
}
