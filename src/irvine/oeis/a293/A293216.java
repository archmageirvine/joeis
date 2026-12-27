package irvine.oeis.a293;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a260.A260443;

/**
 * A293216 a(n) = Product_{d|n, d&lt;n} A260443(d).
 * @author Gregory Morse
 */
public class A293216 extends Sequence1 {

  private final DirectSequence mSource;
  private long mN = 0;

  A293216(final DirectSequence source) {
    mSource = source;
  }

  /** Construct the sequence. */
  public A293216() {
    this(DirectSequence.create(new A260443()));
  }

  @Override
  public Z next() {
    Z product = Z.ONE;
    for (final Z d : Jaguar.factor(++mN).divisors()) {
      if (d.longValue() != mN) {
        product = product.multiply(mSource.a(d));
      }
    }
    return product;
  }
}
