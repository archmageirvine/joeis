package irvine.oeis.a179;

import java.util.ArrayList;
import java.util.List;

import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence3;

/**
 * A179487 G.f. satisfies: A(x)^(1/3) = x + A(x) + A(A(x)) + A(A(A(x))) + A(A(A(A(x)))) +... where A(x) = Sum_{n&gt;=1} a(n)*x^(2n-1).
 * @author Gregory Morse
 */
public class A179487 extends Sequence3 {

  private final A179486 mSeq = new A179486();
  private final List<Z> mA = new ArrayList<>();

  @Override
  public Z next() {
    mA.add(mSeq.next());
    return SeriesRing.SZ.pow(SeriesRing.SZ.create(mA), 3).coeff(mA.size() - 1);
  }
}
