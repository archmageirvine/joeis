package irvine.oeis.a317;

import irvine.oeis.DirichletSquareRootSequence;
import irvine.oeis.a235.A235199;

/**
 * A317929 Numerators of rational valued sequence whose Dirichlet convolution with itself yields A235199, which is a multiplicative permutation of natural numbers.
 * @author Gregory Morse
 */
public class A317929 extends DirichletSquareRootSequence {

  /** Construct the sequence. */
  public A317929() {
    super(1, new A235199(), NUM);
  }
}
