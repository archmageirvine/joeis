package irvine.oeis.a373;

import irvine.oeis.a003.A003415;
import irvine.oeis.a085.A085731;
import irvine.oeis.a107.A107463;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A373379 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A003415(i) = A003415(j), A085731(i) = A085731(j) and A107463(i) = A107463(j), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A373379 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A373379() {
    super(1, new A003415().skip(), new A085731(), new A107463().skip());
  }
}
