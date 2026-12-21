package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a000.A000731;
import irvine.oeis.a006.A006352;

/**
 * A403456 Expansion of Product_{k&gt;=1} (1 - x^k)^8 * E_2(x).
 * @author Gregory Morse
 */
public class A403456 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403456() {
    super(0, new A000731(), new A006352());
  }
}
