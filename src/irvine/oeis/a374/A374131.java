package irvine.oeis.a374;

import irvine.oeis.PrependSequence;
import irvine.oeis.a083.A083345;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A374131 Lexicographically earliest infinite sequence such that for all i, j &gt;= 1, a(i) = a(j) =&gt; f(i) = f(j), where f(1) = 1, and for n &gt; 1, f(n) = [A083345(n), A374132(n), A374133(n)], where A083345 is the numerator of the fully additive function with a(p) = 1/p, and A374132 and A374133 are the 2- and 3-adic valuations of A276085, which is fully additive with a(p) = p#/p.
 * @author Gregory Morse
 */
public class A374131 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A374131() {
    super(1,
      new PrependSequence(new A083345().skip(1), -1),
      new PrependSequence(new A374132(), -1),
      new PrependSequence(new A374133(), -1));
  }
}
