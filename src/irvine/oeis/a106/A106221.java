package irvine.oeis.a106;

import irvine.oeis.transform.GreedyConvolutionPower;

/**
 * A106221 Self-convolution 4th power equals A106220, which consists entirely of digits {0,1,2,3} after the initial terms {1,4}.
 * @author Gregory Morse
 */
public class A106221 extends GreedyConvolutionPower {
  /** Construct the sequence. */
  public A106221() {
    super(4, 0, true);
  }
}
