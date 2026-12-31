package irvine.oeis.a402;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a005.A005171;
import irvine.oeis.a109.A109606;

/**
 * A402610 allocated for Wesley Ivan Hurt.
 * @author Sean A. Irvine
 */
public class A402610 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A402610() {
    super(1, new A109606(), 1, new A005171(), 1);
  }
}
