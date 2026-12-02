package irvine.oeis.a400;

import irvine.oeis.a360.A360121;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A400841 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A360121(i) = A360121(j), for all i, j &gt;= 1, where A360121 is Dirichlet convolution of A342001 with A342002.
 * @author Gregory Morse
 */
public class A400841 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A400841() {
    super(1, new A360121());
  }
}
