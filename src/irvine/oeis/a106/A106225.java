package irvine.oeis.a106;

import irvine.oeis.transform.GreedyConvolutionPower;

/**
 * A106225 Self-convolution 6th power equals A106224, which consists entirely of digits {0,1,2,3,4,5} after the initial terms {1,6}.
 * @author Gregory Morse
 */
public class A106225 extends GreedyConvolutionPower {
  /** Construct the sequence. */
  public A106225() {
    super(6, 0, true);
  }
}
