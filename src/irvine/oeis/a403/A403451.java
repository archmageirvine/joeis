package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a008.A008410;
import irvine.oeis.a010.A010824;

/**
 * A403451 Expansion of Product_{k&gt;=1} (1 - x^k)^18 * E_4(x)^2.
 * @author Gregory Morse
 */
public class A403451 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403451() {
    super(0, new A010824(), new A008410());
  }
}
