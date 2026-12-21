package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a004.A004009;
import irvine.oeis.a010.A010828;

/**
 * A403453 Expansion of Product_{k&gt;=1} (1 - x^k)^22 * E_4(x).
 * @author Gregory Morse
 */
public class A403453 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403453() {
    super(0, new A010828(), new A004009());
  }
}
