package irvine.oeis.a360;

import irvine.oeis.a008.A008793;
import irvine.oeis.a071.A071095;
import irvine.oeis.transform.IndexedExpressionSequence;

/**
 * A360612 Number of binary operators defined on the finite chain L_n={0,1,...n}, C:L_n^2-&gt; L_n, which are increasing in each argument, and satisfy the boundary conditions C(0,n)=C(n,0)=0 and C(n,n)=n.
 * @author Gregory Morse
 */
public class A360612 extends IndexedExpressionSequence {

  /** Construct the sequence. */
  public A360612() {
    super(1, (n, s) -> s[0].a(n).subtract(s[1].a(n - 1)),
      source(0, new A008793()), source(0, new A071095()));
  }
}
