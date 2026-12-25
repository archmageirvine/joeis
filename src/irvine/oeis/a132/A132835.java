package irvine.oeis.a132;

import irvine.oeis.transform.GreedyConvolutionPower;

/**
 * A132835 Largest terms a(n) forming a self-convolution cube of an integer sequence (A132836) such that: a(n) &lt;= 3*a(n-1) for n&gt;0 with a(0)=1.
 * @author Gregory Morse
 */
public class A132835 extends GreedyConvolutionPower {
  /** Construct the sequence. */
  public A132835() {
    super(3, 3, false);
  }
}
