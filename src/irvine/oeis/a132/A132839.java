package irvine.oeis.a132;

import irvine.oeis.transform.GreedyConvolutionPower;

/**
 * A132839 Largest terms a(n) forming a self-convolution 5th power of an integer sequence (A132840) such that: a(n) &lt;= 5*a(n-1) for n&gt;0 with a(0)=1.
 * @author Gregory Morse
 */
public class A132839 extends GreedyConvolutionPower {
  /** Construct the sequence. */
  public A132839() {
    super(5, 5, false);
  }
}
