package irvine.oeis.a317;

import irvine.oeis.DirichletSquareRootSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a001.A001221;

/**
 * A317937 Numerators of sequence whose Dirichlet convolution with itself yields sequence A001221 (omega n) + A063524 (1, 0, 0, 0, ...).
 * @author Gregory Morse
 */
public class A317937 extends DirichletSquareRootSequence {

  /** Construct the sequence. */
  public A317937() {
    super(1, new PrependSequence(1, new A001221().skip(1), 1), NUM);
  }
}
