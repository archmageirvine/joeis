package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.a032.A032742;
import irvine.oeis.a302.A302042;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A323888 Lexicographically earliest sequence such that for all i, j, a(i) = a(j) =&gt; f(i) = f(j) where f(n) = [A032742(n),A302042(n)] for all n &gt; 1, with f(1) = 0.
 * [A032742(n),A302042(n)] for all n &gt; 1, with f(1) = 0.
 * @author Gregory Morse
 */
public class A323888 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323888() {
    super(1, new SimpleTransformSequence(new A032742(), (n, v) -> n == 1 ? Z.ZERO : v),
      new A302042());
  }
}
