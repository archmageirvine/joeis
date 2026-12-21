package irvine.oeis.a400;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a000.A000040;

/**
 * A400055 Product of the prime bases of the prime powers strictly between prime(n) and prime(n+1).
 * @author Gregory Morse
 */
public class A400055 extends Combiner {

  /** Construct the sequence. */
  public A400055() {
    super(1, new A000040(), new A000040().skip(), (p, q) -> {
      Z product = Z.ONE;
      for (Z k = p.add(1); k.compareTo(q) < 0; k = k.add(1)) {
        final FactorSequence fs = Jaguar.factor(k);
        if (fs.omega() == 1) {
          product = product.multiply(fs.toZArray()[0]);
        }
      }
      return product;
    });
  }
}
