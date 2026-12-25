package irvine.oeis.a106;

import irvine.oeis.transform.GreedyConvolutionPower;

/**
 * A106219 Self-convolution cube-root of A106216, which consists entirely of digits {0,1,2} after the initial terms {1,3}.
 * @author Gregory Morse
 */
public class A106219 extends GreedyConvolutionPower {
  /** Construct the sequence. */
  public A106219() {
    super(3, 0, true);
  }
}
