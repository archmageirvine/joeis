package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a000.A000729;
import irvine.oeis.a013.A013974;

/**
 * A403435 Expansion of Product_{k&gt;=1} (1 - x^k)^6 * E_4(x) * E_6(x).
 * @author Gregory Morse
 */
public class A403435 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403435() {
    super(0, new A000729(), new A013974());
  }
}
