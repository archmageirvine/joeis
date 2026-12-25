package irvine.oeis.a132;

import irvine.oeis.transform.GreedyConvolutionPower;

/**
 * A132832 Largest integer terms forming a self-convolution square-root of a sequence A132831 such that: A132831(n) &lt;= 2*A132831(n-1) for n&gt;0 with A132831(0)=1.
 * @author Gregory Morse
 */
public class A132832 extends GreedyConvolutionPower {
  /** Construct the sequence. */
  public A132832() {
    super(2, 2, true);
  }
}
