package irvine.oeis.a400;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a005.A005171;

/**
 * A400056 allocated for Wesley Ivan Hurt.
 * @author Sean A. Irvine
 */
public class A400056 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A400056() {
    super(new A005171(), 1);
  }
}
