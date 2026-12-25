package irvine.oeis.a132;

import irvine.oeis.transform.GreedyConvolutionPower;

/**
 * A132834 Largest integer terms forming a self-convolution square-root of a sequence (A132833) such that: A132833(n) &lt;= 3*A132833(n-1) for n&gt;0 with A132833(0)=1.
 * @author Gregory Morse
 */
public class A132834 extends GreedyConvolutionPower {
  /** Construct the sequence. */
  public A132834() {
    super(2, 3, true);
  }
}
