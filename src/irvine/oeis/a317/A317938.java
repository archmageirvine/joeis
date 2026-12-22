package irvine.oeis.a317;

import irvine.oeis.DirichletSquareRootSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a001.A001222;

/**
 * A317938 Numerators of rational valued sequence whose Dirichlet convolution with itself yields sequence A001222 (bigomega n) + A063524 (1, 0, 0, 0, ...).
 * @author Gregory Morse
 */
public class A317938 extends DirichletSquareRootSequence {

  /** Construct the sequence. */
  public A317938() {
    super(1, new PrependSequence(1, new A001222().skip(1), 1), NUM);
  }
}
