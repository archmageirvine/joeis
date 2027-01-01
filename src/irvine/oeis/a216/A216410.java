package irvine.oeis.a216;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A216410 E.g.f.: Series_Reversion( 2*Sw(x/2) ) where Sw(x) = Sum_{n&gt;=0} (-1)^n*(2*n+2)^(2*n) * x^(2*n+1)/(2*n+1)!.
 * @author Gregory Morse
 */
public class A216410 extends Sequence1 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final List<Q> mA = new ArrayList<>(List.of(Q.ZERO));
  private int mN = 0;

  @Override
  public Z next() {
    final int d = 2 * ++mN - 1;
    final Z b = Z.valueOf(mN).pow(d - 1);
    mA.add(new Q((mN & 1) == 1 ? b : b.negate(), Functions.FACTORIAL.z(d)));
    final Q c = RING.reversion(RING.create(mA)).coeff(d);
    mA.add(Q.ZERO);
    return c.multiply(Functions.FACTORIAL.z(d)).toZ();
  }
}
