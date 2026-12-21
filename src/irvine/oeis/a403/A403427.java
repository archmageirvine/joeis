package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a002.A002107;
import irvine.oeis.a013.A013974;

/**
 * A403427 Expansion of Product_{k&gt;=1} (1 - x^k)^2 * E_4(x) * E_6(x).
 * @author Gregory Morse
 */
public class A403427 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403427() {
    super(0, new A002107(), new A013974());
  }
}
