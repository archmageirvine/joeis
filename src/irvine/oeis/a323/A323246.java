package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A323246 Lexicographically earliest sequence such that for all i, j, a(i) = a(j) =&gt; f(i) = f(j), where f(n) = A323248(n) for n &gt; 1, and f(1) = -1.
 * @author Gregory Morse
 */
public class A323246 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323246() {
    super(1, new SimpleTransformSequence(1, new A323248(), (n, v) -> n == 1 ? Z.NEG_ONE : v));
  }
}
