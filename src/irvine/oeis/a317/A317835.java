package irvine.oeis.a317;

import irvine.oeis.DirichletSquareRootSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a003.A003415;

/**
 * A317835 Numerators of rational valued sequence whose Dirichlet convolution with itself yields sequence A003415 (arithmetic derivative of n) + A063524 (1, 0, 0, 0, ...).
 * @author Gregory Morse
 */
public class A317835 extends DirichletSquareRootSequence {

  /** Construct the sequence. */
  public A317835() {
    super(1, new PrependSequence(1, new A003415().skip(2), 1), NUM);
  }
}
