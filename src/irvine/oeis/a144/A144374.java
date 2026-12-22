package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A144374 Triangle T(n,k), n&gt;=1, 1&lt;=k&lt;=n, read by rows, where sequence a_k of column k begins with (k+1) 1's and a_k(n) shifts k places down under Dirichlet convolution.
 * @author Gregory Morse
 */
public class A144374 extends LambdaTriangle {

  /** Construct the sequence. */
  public A144374() {
    this(new DirichletShiftSequence.Table(true, true));
  }

  private A144374(final DirichletShiftSequence.Table table) {
    super(1, 1, 1, table::get);
  }
}
