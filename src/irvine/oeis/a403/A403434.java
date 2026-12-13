package irvine.oeis.a403;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a000.A000729;
import irvine.oeis.a004.A004009;

/**
 * A403434 allocated for Karan Sharma.
 * @author Gregory Morse
 */
public class A403434 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A403434() {
    super(new A000729(), new A004009());
  }
}
