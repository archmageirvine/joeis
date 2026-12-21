package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.a003.A003415;
import irvine.oeis.a085.A085731;
import irvine.oeis.a359.A359550;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A379240 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), for all i, j, where f(n) = [A003415(n), A085731(n)] if A359550(n) = 1, otherwise f(n) = n.
 * @author Gregory Morse
 */
public class A379240 extends RestrictedGrowthTransformSequence {

  private static final A359550 TEST = new A359550();

  /** Construct the sequence. */
  public A379240() {
    super(1, new SimpleTransformSequence(1, new RestrictedGrowthTransformSequence(1, new A003415().skip(1), new A085731()), (n, t) -> TEST.a(n).isOne() ? t : Z.valueOf(-n)));
  }
}
