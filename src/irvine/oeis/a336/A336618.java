package irvine.oeis.a336;

import irvine.math.z.Z;
import irvine.oeis.transform.FactorizationStatistic;

/**
 * A336618 Maximum divisor of n! with equal prime multiplicities.
 * @author Gregory Morse
 */
public class A336618 extends FactorizationStatistic {

  /** Construct the sequence. */
  public A336618() {
    super(true, fs -> {
      Z best = Z.ONE;
      Z product = Z.ONE;
      for (final Z p : fs.toZArray()) {
        product = product.multiply(p);
        best = best.max(product.pow(fs.getExponent(p)));
      }
      return best;
    });
  }
}
