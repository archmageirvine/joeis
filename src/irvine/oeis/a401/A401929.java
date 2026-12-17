package irvine.oeis.a401;

import irvine.oeis.a007.A007947;
import irvine.oeis.a328.A328571;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A401929 Lexicographically  earliest infinite sequence such that a(i) = a(j) =&gt; A007947(i) = A007947(j) and A328571(i) = A328571(j) for all i, j &gt;= 1, where A328571(n) = A007947(A276086(n)), i.e., the squarefree kernel of the primorial base exp-function.
 * @author Gregory Morse
 */
public class A401929 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A401929() {
    super(1, new A007947(), new A328571().skip(1));
  }
}
