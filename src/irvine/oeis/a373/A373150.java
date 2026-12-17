package irvine.oeis.a373;

import irvine.oeis.PrependSequence;
import irvine.oeis.a003.A003415;
import irvine.oeis.a085.A085731;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A373150 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; f(i) = f(j), where f(1) = 1, and for n&gt;1, f(n) = [A003415(n), A085731(n), A373148(n)], for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A373150 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A373150() {
    super(1,
      new PrependSequence(new A003415().skip(2), -1),
      new PrependSequence(new A085731().skip(1), -1),
      new PrependSequence(new A373148(), -1));
  }
}
