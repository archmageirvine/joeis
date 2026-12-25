package irvine.oeis.a106;

import irvine.oeis.transform.GreedyConvolutionPower;

/**
 * A106223 Self-convolution 5th power equals A106222, which consists entirely of digits {0,1,2,3,4} after the initial terms {1,5}.
 * @author Gregory Morse
 */
public class A106223 extends GreedyConvolutionPower {
  /** Construct the sequence. */
  public A106223() {
    super(5, 0, true);
  }
}
