package irvine.oeis.a323;

import irvine.oeis.PrependSequence;
import irvine.oeis.a001.A001222;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A323240 Lexicographically earliest sequence such that for all i, j, a(i) = a(j) =&gt; f(i) = f(j), where f(n) = [A001222(n), A323244(n)] for n &gt; 1, and f(1) = 0.
 * @author Gregory Morse
 */
public class A323240 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323240() {
    super(1, new PrependSequence(new A001222().skip(1), -1), new PrependSequence(new A323244().skip(1), -1));
  }
}
