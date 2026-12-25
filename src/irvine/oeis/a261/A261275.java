package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A261275 Number of set partitions C_t(n) of {1,2,...,t} into at most n parts, with an even number of elements in each part distinguished by marks; triangle C_t(n), t&gt;=0, 0&lt;=n&lt;=t, read by rows.
 * @author Gregory Morse
 */
public class A261275 extends Triangle {

  /** Construct the sequence. */
  public A261275() {
    super(0);
  }

  @Override
  protected Z compute(final int n, final int k) {
    final Z value = Functions.STIRLING2.z(n, k).shiftLeft(n - k);
    return k == 0 ? value : get(n, k - 1).add(value);
  }
}
