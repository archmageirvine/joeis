package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A328577 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(0) = 0 and f(n&gt;0) = A328572(n), for all i, j.
 * @author Gregory Morse
 */
public class A328577 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A328577() {
    super(0, new SimpleTransformSequence(0, new A328572(), (n, t) -> n == 0 ? Z.NEG_ONE : t));
  }
}
