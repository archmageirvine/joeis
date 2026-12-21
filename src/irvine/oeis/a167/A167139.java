package irvine.oeis.a167;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a005.A005649;

/**
 * A167139 G.f.: Sum_{n&gt;=0} A005649(n)^2 * log(1+x)^n/n! where 1/(1-x)^2 = Sum_{n&gt;=0} A005649(n)*log(1+x)^n/n!.
 * @author Gregory Morse
 */
public class A167139 extends Sequence0 {

  private final List<Z> mSquares = new ArrayList<>();
  private final Sequence mSeq;

  A167139(final Sequence seq) {
    mSeq = seq;
  }

  /** Construct the sequence. */
  public A167139() {
    this(new A005649());
  }

  @Override
  public Z next() {
    final int n = mSquares.size();
    mSquares.add(mSeq.next().square());
    Z sum = Z.ZERO;
    for (int k = 0; k <= n; ++k) {
      sum = sum.add(Functions.STIRLING1.z(n, k).multiply(mSquares.get(k)));
    }
    return sum.divide(Functions.FACTORIAL.z(n));
  }
}
