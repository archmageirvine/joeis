package irvine.oeis.a317;

import irvine.oeis.DirichletSquareRootSequence;
import irvine.oeis.a175.A175851;

/**
 * A317830 Numerators of rational valued sequence whose Dirichlet convolution with itself yields A175851, the ordinal transform of the nextprime function, A151800.
 * @author Gregory Morse
 */
public class A317830 extends DirichletSquareRootSequence {

  /** Construct the sequence. */
  public A317830() {
    super(1, new A175851(), NUM);
  }
}
