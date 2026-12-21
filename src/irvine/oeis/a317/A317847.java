package irvine.oeis.a317;

import irvine.oeis.DirichletSquareRootSequence;
import irvine.oeis.a303.A303757;

/**
 * A317847 Numerators of sequence whose Dirichlet convolution with itself yields A303757, the ordinal transform of function a(1) = 0; a(n) = phi(n) for n &gt; 1, where phi is Euler's totient function (A000010).
 * @author Gregory Morse
 */
public class A317847 extends DirichletSquareRootSequence {

  /** Construct the sequence. */
  public A317847() {
    super(1, new A303757(), NUM);
  }
}
