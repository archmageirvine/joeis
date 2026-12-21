package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a004.A004009;
import irvine.oeis.a010.A010824;

/**
 * A403450 Expansion of Product_{k&gt;=1} (1 - x^k)^18 * E_4(x).
 * @author Gregory Morse
 */
public class A403450 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403450() {
    super(0, new A010824(), new A004009());
  }
}
