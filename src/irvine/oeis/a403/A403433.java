package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a000.A000727;
import irvine.oeis.a013.A013973;

/**
 * A403433 Expansion of Product_{k&gt;=1} (1 - x^k)^4 * E_6(x).
 * @author Gregory Morse
 */
public class A403433 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403433() {
    super(new A000727(), new A013973());
  }
}
