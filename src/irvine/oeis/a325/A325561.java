package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.a234.A234741;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A325561 Lexicographically earliest sequence such that for all i, j, a(i) = a(j) =&gt; f(i) = f(j) where f(n) = A234741(n) except for those numbers for which A234741(n) = n, in which case f(n) = 0.
 * @author Gregory Morse
 */
public class A325561 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A325561() {
    super(1, new SimpleTransformSequence(1, new A234741(), (n, t) -> t.equals(Z.valueOf(n)) ? Z.ZERO : t));
  }
}
