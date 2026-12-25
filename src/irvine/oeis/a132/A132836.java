package irvine.oeis.a132;

import irvine.oeis.transform.GreedyConvolutionPower;

/**
 * A132836 Largest integer terms forming a self-convolution cube-root of a sequence (A132835) such that: A132835(n) &lt;= 3*A132835(n-1) for n&gt;0 with A132835(0)=1.
 * @author Gregory Morse
 */
public class A132836 extends GreedyConvolutionPower {
  /** Construct the sequence. */
  public A132836() {
    super(3, 3, true);
  }
}
