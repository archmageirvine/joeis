package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a000.A000727;
import irvine.oeis.a006.A006352;

/**
 * A403454 Expansion of Product_{k&gt;=1} (1 - x^k)^4 * E_2(x).
 * @author Gregory Morse
 */
public class A403454 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403454() {
    super(0, new A000727(), new A006352());
  }
}
