package irvine.oeis.a316;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.RestrictedFactorizationSequence;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A316439 Irregular triangle where T(n,k) is the number of factorizations of n into k factors &gt; 1, with k ranging from 1 to Omega(n).
 * @author Gregory Morse
 */
public class A316439 extends BaseTriangle {

  /** Construct the sequence. */
  public A316439() {
    super(1, 2, 1, r -> Functions.BIG_OMEGA.i(r + 2L));
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return new RestrictedFactorizationSequence(d -> true, false, length -> length == k).a(n);
  }
}
