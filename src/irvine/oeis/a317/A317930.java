package irvine.oeis.a317;

import irvine.oeis.DirichletSquareRootSequence;
import irvine.oeis.a234.A234840;

/**
 * A317930 Numerators of rational valued sequence whose Dirichlet convolution with itself yields A234840, which is a multiplicative permutation of natural numbers.
 * @author Gregory Morse
 */
public class A317930 extends DirichletSquareRootSequence {

  /** Construct the sequence. */
  public A317930() {
    super(1, new A234840(), NUM);
  }
}
