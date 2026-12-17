package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a000.A000727;
import irvine.oeis.a058.A058550;

/**
 * A403432 Expansion of Product_{k&gt;=1} (1 - x^k)^4 * E_4(x)^2 * E_6(x).
 * @author Gregory Morse
 */
public class A403432 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403432() {
    super(new A000727(), new A058550());
  }
}
