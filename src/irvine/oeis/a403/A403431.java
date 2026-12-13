package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a000.A000727;
import irvine.oeis.a008.A008410;

/**
 * A403431 allocated for Karan Sharma.
 * @author Gregory Morse
 */
public class A403431 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403431() {
    super(new A000727(), new A008410());
  }
}
