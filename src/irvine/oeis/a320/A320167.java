package irvine.oeis.a320;

import irvine.math.z.Z;
import irvine.oeis.RestrictedFactorizationSequence;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A320167 Regular triangle where T(n,k) = Sum (-1)^i, where the sum is over all factorizations of n into i factors that are all &gt; 1 and &lt;= k.
 * @author Gregory Morse
 */
public class A320167 extends LambdaTriangle {

  /** Construct the sequence. */
  public A320167() {
    super(1, 1, 1, (n, k) -> new RestrictedFactorizationSequence(d -> d.compareTo(Z.valueOf(k)) <= 0,
        false, l -> (l & 1) == 0).a(n).subtract(new RestrictedFactorizationSequence(d -> d.compareTo(Z.valueOf(k)) <= 0,
          false, l -> (l & 1) != 0).a(n)));
  }
}
