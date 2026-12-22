package irvine.oeis.a317;

import irvine.oeis.DirichletSquareRootSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a051.A051953;

/**
 * A317846 Numerators of rational valued sequence whose Dirichlet convolution with itself yields sequence A051953 (cototient of n) + A063524 (1, 0, 0, 0, ...).
 * @author Gregory Morse
 */
public class A317846 extends DirichletSquareRootSequence {

  /** Construct the sequence. */
  public A317846() {
    super(1, new PrependSequence(1, new A051953().skip(1), 1), NUM);
  }
}
