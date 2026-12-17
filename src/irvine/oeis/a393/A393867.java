package irvine.oeis.a393;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A393867 Logarithmic derivative of A393866.
 * @author Gregory Morse
 */
public class A393867 extends Sequence1 {

  private static final PolynomialRingField<Z> RING = new PolynomialRingField<>(IntegerField.SINGLETON);
  private final A393866 mSeq = new A393866();
  private final Polynomial<Z> mA = RING.empty();
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      mA.add(mSeq.next());
    }
    mA.add(mSeq.next());
    return RING.coeff(RING.diff(mA), mA, mN);
  }
}
