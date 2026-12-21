package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a010.A010826;
import irvine.oeis.a013.A013973;

/**
 * A403452 Expansion of Product_{k&gt;=1} (1 - x^k)^20 * E_6(x).
 * @author Gregory Morse
 */
public class A403452 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403452() {
    super(0, new A010826(), new A013973());
  }
}
