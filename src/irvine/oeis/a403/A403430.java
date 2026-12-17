package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a000.A000727;
import irvine.oeis.a013.A013974;

/**
 * A403430 Expansion of Product_{k&gt;=1} (1 - x^k)^4 * E_4(x) * E_6(x).
 * @author Gregory Morse
 */
public class A403430 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403430() {
    super(new A000727(), new A013974());
  }
}
