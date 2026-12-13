package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a000.A000727;
import irvine.oeis.a058.A058550;

/**
 * A403432 allocated for Karan Sharma.
 * @author Gregory Morse
 */
public class A403432 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403432() {
    super(new A000727(), new A058550());
  }
}
