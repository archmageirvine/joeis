package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a000.A000739;
import irvine.oeis.a013.A013974;

/**
 * A403448 Expansion of Product_{k&gt;=1} (1 - x^k)^16 * E_4(x) * E_6(x).
 * @author Gregory Morse
 */
public class A403448 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403448() {
    super(0, new A000739(), new A013974());
  }
}
