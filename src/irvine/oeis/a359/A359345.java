package irvine.oeis.a359;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A359345 Roots of largest pandigital squares with n digits.
 * @author Gregory Morse
 */
public class A359345 extends AbstractSequence {

  private int mN = 9;

  /** Construct the sequence. */
  public A359345() {
    super(10);
  }

  @Override
  public Z next() {
    Z k = Z.TEN.pow(++mN).subtract(1).sqrt();
    while (!Predicates.PANDIGITAL.is(k.square())) {
      k = k.subtract(1);
    }
    return k;
  }
}
