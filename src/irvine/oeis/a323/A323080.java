package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a252.A252463;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A323080 Lexicographically earliest such sequence a that for all i, j, a(i) = a(j) =&gt; f(i) = f(j), where f(1)=0, and f(n) = A252463(n) for n &gt; 1.
 * f(1)=0, and f(n) = A252463(n) for n &gt; 1.
 * @author Gregory Morse
 */
public class A323080 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323080() {
    this(new A252463());
  }

  private A323080(final A252463 parent) {
    super(1, new CachedSequence(1, n -> n.isOne() ? Z.ZERO : parent.a(n)));
  }
}
