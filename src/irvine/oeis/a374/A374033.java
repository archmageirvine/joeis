package irvine.oeis.a374;

import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a108.A108951;
import irvine.oeis.a373.A373158;

/**
 * A374033 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A278226(A373985(i)) = A278226(A373985(j)), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A374033 extends A374032 {

  private static final DirectSequence A108951 = new A108951();
  private static final DirectSequence A373158 = new A373158();

  /** Construct the sequence. */
  public A374033() {
    // Evaluate A373985 directly, without retaining its entire history.
    super(new LambdaSequence(1, n -> gcd(A108951.a(n), A373158.a(n))));
  }
}
