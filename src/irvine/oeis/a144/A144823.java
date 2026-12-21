package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A144823 Square array A(n,k), n&gt;=1, k&gt;=1, read by antidiagonals, with A(1,k)=1 and sequence a_k of column k shifts left when Dirichlet convolution with a_k (DC:(b,a_k)-&gt;a) applied k times.
 * @author Gregory Morse
 */
public class A144823 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A144823() {
    super(1, new DirichletShiftSequence.Table(false, false));
  }
}
