package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a000.A000729;
import irvine.oeis.a058.A058550;

/**
 * A403437 Expansion of Product_{k&gt;=1} (1 - x^k)^6 * E_4(x)^2 * E_6(x).
 * @author Gregory Morse
 */
public class A403437 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403437() {
    super(0, new A000729(), new A058550());
  }
}
