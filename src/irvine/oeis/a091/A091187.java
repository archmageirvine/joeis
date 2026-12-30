package irvine.oeis.a091;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a001.A001006;
import irvine.oeis.triangle.Triangle;

/**
 * A091187 Triangle read by rows: T(n,k) is the number of ordered trees with n edges and k branches.
 * @author Gregory Morse
 */
public class A091187 extends Triangle {

  private final A001006 mMotzkin = new A001006();
  private final List<Z> mValues = new ArrayList<>();

  /** Construct the sequence. */
  public A091187() {
    setOffset(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    while (mValues.size() <= k) {
      mValues.add(mMotzkin.next());
    }
    return Binomial.binomial(n, k).multiply(mValues.get(k));
  }
}
