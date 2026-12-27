package irvine.oeis.a035;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.BikTransformSequence;
import irvine.oeis.transform.EulerTransform;

/**
 * A035082 Number of rooted polygonal cacti (Husimi graphs) with n nodes.
 * @author Sean A. Irvine
 */
public class A035082 extends Sequence0 {

  protected static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  protected final Polynomial<Z> mA = RING.empty();

  private final Sequence mBik = new BikTransformSequence(0, new Sequence1() {
    @Override
    public Z next() {
      return mA.coeff(mA.size() - 1);
    }
  }, 0).skip(1);
  private final Sequence mTransform = new EulerTransform(new Sequence1() {
    @Override
    public Z next() {
      return mBik.next().subtract(mA.coeff(mA.size() - 1));
    }
  }, 1);

  @Override
  public Z next() {
    final Z term = mA.isEmpty() ? Z.ZERO : mTransform.next();
    mA.add(term);
    return term;
  }
}
