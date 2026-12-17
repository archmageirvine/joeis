package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A344180 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j) for all i, j &gt;= 0, where f(n) = 0 if n is a Fibbinary number (A003714), otherwise f(n) = n.
 * @author Gregory Morse
 */
public class A344180 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A344180() {
    super(0, new LambdaSequence(0, n -> Z.valueOf((n & (n >> 1)) == 0 ? 0 : n)));
  }
}
