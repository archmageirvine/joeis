package irvine.oeis.a398;

import irvine.oeis.a057.A057627;
import irvine.oeis.a070.A070548;
import irvine.oeis.a070.A070549;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A398144 a(n) is the number of pairs (i,j) with mu(i) = mu(j), 1 &lt;= i,j &lt;= n, where mu = A008683 (Moebius function).
 * @author Gregory Morse
 */
public class A398144 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A398144() {
    super(1, (n, s) -> s[0].a(n).square().add(s[1].a(n).square()).add(s[2].a(n).square()),
      source(1, new A057627()), source(1, new A070548()), source(1, new A070549()));
  }
}
