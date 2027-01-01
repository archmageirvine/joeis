package irvine.oeis.a278;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A278746 E.g.f. A(x) is defined by: A(x) = Integral B(x)*C(x)^2 - B(x)^2*C(x) dx, where B(x) and C(x) are described by A278747 and A278748, respectively.
 * @author Gregory Morse
 */
public class A278746 extends AbstractSequence {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final List<Q> mA = new ArrayList<>(List.of(Q.ZERO));
  private final List<Q> mB = new ArrayList<>(List.of(Q.ONE));
  private final List<Q> mC = new ArrayList<>(List.of(Q.TWO));
  private final int mComponent;
  private int mN;

  protected A278746(final int component) {
    super(component == 0 ? 1 : 0);
    mComponent = component;
    mN = getOffset();
  }

  /** Construct the sequence. */
  public A278746() {
    this(0);
  }

  private Q term(final Series<Q> b, final Series<Q> c) {
    return RING.multiply(RING.multiply(b, c), RING.subtract(c, b)).coeff(mN - 2).divide(mN - 1);
  }

  @Override
  public Z next() {
    if (mN++ == 0) {
      return mComponent == 1 ? Z.ONE : Z.TWO;
    }
    final Series<Q> a = RING.create(mA);
    final Series<Q> b = RING.create(mB);
    final Series<Q> c = RING.create(mC);
    final Q u = term(b, c);
    final Q v = term(c, a);
    final Q w = term(a, b);
    mA.add(u);
    mB.add(v);
    mC.add(w);
    return (mComponent == 0 ? u : mComponent == 1 ? v : w).multiply(Functions.FACTORIAL.z(mN - 1)).toZ();
  }
}
