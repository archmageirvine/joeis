package irvine.oeis.a323;

import irvine.oeis.PrependSequence;
import irvine.oeis.a322.A322867;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A323168 Lexicographically earliest sequence such that for all i, j, a(i) = a(j) =&gt; f(i) = f(j), where f(n) = [A322867(n), A323174(n)] for n &gt; 1, and f(1) = 0.
 * @author Gregory Morse
 */
public class A323168 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323168() {
    super(1, new PrependSequence(new A322867().skip(1), -1), new PrependSequence(new A323174().skip(1), -1));
  }
}
