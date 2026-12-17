package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a000.A000727;
import irvine.oeis.a004.A004009;

/**
 * A403429 Expansion of Product_{k&gt;=1} (1 - x^k)^4 * E_4(x).
 * @author Gregory Morse
 */
public class A403429 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403429() {
    super(new A000727(), new A004009());
  }
}
