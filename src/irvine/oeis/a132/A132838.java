package irvine.oeis.a132;

import irvine.oeis.transform.GreedyConvolutionPower;

/**
 * A132838 Largest integer terms forming a self-convolution 4th root of a sequence (A132837) such that: A132837(n) &lt;= 4*A132837(n-1) for n&gt;0 with A132837(0)=1.
 * @author Gregory Morse
 */
public class A132838 extends GreedyConvolutionPower {
  /** Construct the sequence. */
  public A132838() {
    super(4, 4, true);
  }
}
