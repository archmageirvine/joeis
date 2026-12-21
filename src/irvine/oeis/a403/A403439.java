package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a000.A000731;
import irvine.oeis.a013.A013974;

/**
 * A403439 Expansion of Product_{k&gt;=1} (1 - x^k)^8 * E_4(x) * E_6(x).
 * @author Gregory Morse
 */
public class A403439 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403439() {
    super(0, new A000731(), new A013974());
  }
}
