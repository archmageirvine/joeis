package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a000.A000729;
import irvine.oeis.a004.A004009;

/**
 * A403434 Expansion of Product_{k&gt;=1} (1 - x^k)^6 * E_4(x).
 * @author Gregory Morse
 */
public class A403434 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403434() {
    super(new A000729(), new A004009());
  }
}
