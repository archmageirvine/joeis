package irvine.oeis.a132;

import irvine.oeis.transform.GreedyConvolutionPower;

/**
 * A132837 Largest terms a(n) forming a self-convolution 4th power of an integer sequence (A132838) such that: a(n) &lt;= 4*a(n-1) for n&gt;0 with a(0)=1.
 * @author Gregory Morse
 */
public class A132837 extends GreedyConvolutionPower {
  /** Construct the sequence. */
  public A132837() {
    super(4, 4, false);
  }
}
