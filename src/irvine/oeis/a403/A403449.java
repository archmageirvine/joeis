package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a000.A000739;
import irvine.oeis.a013.A013973;

/**
 * A403449 Expansion of Product_{k&gt;=1} (1 - x^k)^16 * E_6(x).
 * @author Gregory Morse
 */
public class A403449 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403449() {
    super(0, new A000739(), new A013973());
  }
}
