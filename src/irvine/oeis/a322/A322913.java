package irvine.oeis.a322;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.MobiusTransformSequence;

/**
 * A322913 Inverse Moebius transform of the sequence (n*A032173(n+2): n &gt;= 1).
 * @author Gregory Morse
 */
public class A322913 extends Sequence1 {

  private final List<Z> mA = new ArrayList<>();
  private final List<Z> mB = new ArrayList<>();

  /** Construct the sequence. */
  public A322913() {
    mA.add(Z.ZERO);
    mB.add(Z.ZERO);
    mB.add(Z.ONE);
    mB.add(Z.ONE);
  }

  @Override
  public Z next() {
    // A(x) = x B'(x)/(1-B(x)), where B is the g.f. of A032173.
    final int n = mA.size();
    Z sum = mB.get(n).multiply(n);
    for (int i = 1; i < n; ++i) {
      sum = sum.add(mA.get(i).multiply(mB.get(n - i)));
    }
    mA.add(sum);
    // Mobius inversion recovers n*b(n+2) from the terms already computed.
    mB.add(MobiusTransformSequence.mobiusTransform(mA).divide(n));
    return sum;
  }
}
