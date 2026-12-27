package irvine.oeis.a366;

import irvine.oeis.LambdaSequence;

/**
 * A366540 Number of commutative binary operators defined on the finite chain L_n={0,1,...n}, C:L_n^2-&gt; L_n, which are increasing in each argument, and satisfy the boundary conditions C(0,n)=C(n,0)=0 and C(n,n)=n.
 * @author Gregory Morse
 */
public class A366540 extends LambdaSequence {

  /** Construct the sequence. */
  public A366540() {
    super(1, n -> A366446.count(n, n, true).subtract(A366446.count(n, n - 1, true)));
  }
}
