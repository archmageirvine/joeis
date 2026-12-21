package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a000.A000729;
import irvine.oeis.a006.A006352;

/**
 * A403455 Expansion of Product_{k&gt;=1} (1 - x^k)^6 * E_2(x).
 * @author Gregory Morse
 */
public class A403455 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403455() {
    super(0, new A000729(), new A006352());
  }
}
