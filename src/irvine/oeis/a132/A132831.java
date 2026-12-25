package irvine.oeis.a132;

import irvine.oeis.transform.GreedyConvolutionPower;

/**
 * A132831 Largest terms a(n) forming a self-convolution of an integer sequence (A132832) such that: a(n) &lt;= 2*a(n-1) for n&gt;0 with a(0)=1.
 * @author Gregory Morse
 */
public class A132831 extends GreedyConvolutionPower {
  /** Construct the sequence. */
  public A132831() {
    super(2, 2, false);
  }
}
