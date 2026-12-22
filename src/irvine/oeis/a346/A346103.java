package irvine.oeis.a346;

import irvine.oeis.DirichletSquareRootSequence;
import irvine.oeis.a342.A342920;

/**
 * A346103 Numerators of sequence whose Dirichlet convolution with itself yields A342920.
 * @author Gregory Morse
 */
public class A346103 extends DirichletSquareRootSequence {

  /** Construct the sequence. */
  public A346103() {
    super(1, new A342920(), NUM);
  }
}
