package irvine.oeis.a144;

import irvine.oeis.transform.DirichletShiftSequence;
import irvine.oeis.triangle.AntidiagonalSequence;

/**
 * A144324 Square array A(n,k), n&gt;=1, k&gt;=1, read by antidiagonals, with A(1,k)=1 and sequence a_k of column k shifts left when Dirichlet convolution (DC:(b,b)-&gt;a) applied k times.
 * @author Gregory Morse
 */
public class A144324 extends AntidiagonalSequence {

  /** Construct the sequence. */
  public A144324() {
    super(1, new DirichletShiftSequence.Table(false, true));
  }
}
