package irvine.oeis.a317;

import irvine.oeis.DirichletSquareRootSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a001.A001065;

/**
 * A317845 Numerators of rational valued sequence whose Dirichlet convolution with itself yields sequence A001065 (sum of proper divisors) + A063524 (1, 0, 0, 0, ...).
 * @author Gregory Morse
 */
public class A317845 extends DirichletSquareRootSequence {

  /** Construct the sequence. */
  public A317845() {
    super(1, new PrependSequence(1, new A001065().skip(1), 1), NUM);
  }
}
