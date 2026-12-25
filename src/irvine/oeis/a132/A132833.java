package irvine.oeis.a132;

import irvine.oeis.transform.GreedyConvolutionPower;

/**
 * A132833 Largest terms a(n) forming a self-convolution of an integer sequence (A132834) such that: a(n) &lt;= 3*a(n-1) for n&gt;0 with a(0)=1.
 * @author Gregory Morse
 */
public class A132833 extends GreedyConvolutionPower {
  /** Construct the sequence. */
  public A132833() {
    super(2, 3, false);
  }
}
