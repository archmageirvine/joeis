package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.a276.A276088;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A328576 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(0) = 0 and for n &gt; 0, f(n) = [A276088(n), A328575(n)], for all i, j.
 * @author Gregory Morse
 */
public class A328576 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A328576() {
    super(0, new SimpleTransformSequence(0, new RestrictedGrowthTransformSequence(0, new A276088(), new A328575()), (n, t) -> n == 0 ? Z.ZERO : t));
  }
}
