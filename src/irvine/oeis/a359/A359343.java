package irvine.oeis.a359;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A359343 Square roots of least pandigital squares with n digits.
 * @author Gregory Morse
 */
public class A359343 extends AbstractSequence {

  private int mN = 9;

  /** Construct the sequence. */
  public A359343() {
    super(10);
  }

  @Override
  public Z next() {
    Z k = Z.TEN.pow(++mN - 1).subtract(1).sqrt().add(1);
    while (!Predicates.PANDIGITAL.is(k.square())) {
      k = k.add(1);
    }
    return k;
  }
}
