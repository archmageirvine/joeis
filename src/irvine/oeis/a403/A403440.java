package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a000.A000731;
import irvine.oeis.a008.A008410;

/**
 * A403440 Expansion of Product_{k&gt;=1} (1 - x^k)^8 * E_4(x)^2.
 * @author Gregory Morse
 */
public class A403440 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403440() {
    super(0, new A000731(), new A008410());
  }
}
