package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.a285.A285722;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A331307 Lexicographically earliest infinite sequence such that for all i, j: a(i) = a(j) =&gt; f(i) = f(j), where f(n) = A285722(n), except f(1) = -1.
 * @author Gregory Morse
 */
public class A331307 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A331307() {
    super(1, new SimpleTransformSequence(1, new A285722(), (n, v) -> n == 1 ? Z.NEG_ONE : v));
  }
}
