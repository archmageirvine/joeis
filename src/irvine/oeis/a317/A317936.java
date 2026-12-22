package irvine.oeis.a317;

import irvine.oeis.DirichletSquareRootSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a100.A100995;

/**
 * A317936 Numerators of sequence whose Dirichlet convolution with itself yields A100995 + A063524, that is, the characteristic function of A000961 (prime powers).
 * @author Gregory Morse
 */
public class A317936 extends DirichletSquareRootSequence {

  /** Construct the sequence. */
  public A317936() {
    super(1, new PrependSequence(1, new A100995().skip(1), 1), NUM);
  }
}
