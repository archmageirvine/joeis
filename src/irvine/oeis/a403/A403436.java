package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a000.A000729;
import irvine.oeis.a008.A008410;

/**
 * A403436 Expansion of Product_{k&gt;=1} (1 - x^k)^6 * E_4(x)^2.
 * @author Gregory Morse
 */
public class A403436 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403436() {
    super(0, new A000729(), new A008410());
  }
}
