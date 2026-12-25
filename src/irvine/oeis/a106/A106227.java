package irvine.oeis.a106;

import irvine.oeis.transform.GreedyConvolutionPower;

/**
 * A106227 Self-convolution 7th power equals A106226, which consists entirely of digits {0,1,2,3,4,5,6} after the initial terms {1,7}.
 * @author Gregory Morse
 */
public class A106227 extends GreedyConvolutionPower {
  /** Construct the sequence. */
  public A106227() {
    super(7, 0, true);
  }
}
