package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A328765 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(n) = A328763(n), except for odd numbers &gt; 1, f(n) = 0.
 * @author Gregory Morse
 */
public class A328765 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A328765() {
    super(0, new SimpleTransformSequence(0, new A328763(), (n, x) -> n > 1 && (n & 1) != 0 ? Z.ZERO : x));
  }
}
