package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a000.A000731;
import irvine.oeis.a058.A058550;

/**
 * A403441 Expansion of Product_{k&gt;=1} (1 - x^k)^8 * E_4(x)^2 * E_6(x).
 * @author Gregory Morse
 */
public class A403441 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403441() {
    super(0, new A000731(), new A058550());
  }
}
