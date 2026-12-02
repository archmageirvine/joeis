package irvine.oeis.a401;

import irvine.oeis.a328.A328571;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A401928 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A328571(i) = A328571(j) for all i, j &gt;= 0, where A328571(n) = A007947(A276086(n)), the squarefree kernel of the primorial base exp-function.
 * @author Gregory Morse
 */
public class A401928 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A401928() {
    super(0, new A328571());
  }
}
