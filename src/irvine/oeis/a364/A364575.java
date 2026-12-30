package irvine.oeis.a364;

import irvine.oeis.a005.A005940;
import irvine.oeis.a005.A005941;
import irvine.oeis.transform.DirectTransformSequence;
import irvine.oeis.transform.DirichletInverseFunction;

/**
 * A364575 a(n) = A364574(A005940(1+n)), where A364574 is the Dirichlet inverse of A005941 [the inverse permutation of A005940].
 * @author Gregory Morse
 */
public class A364575 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A364575() {
    super(0, new DirichletInverseFunction(new A005941()::a), new A005940());
  }
}
