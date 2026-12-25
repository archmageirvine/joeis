package irvine.oeis.a132;

import irvine.oeis.transform.GreedyConvolutionPower;

/**
 * A132840 Largest integer terms forming a self-convolution fifth-root of a sequence (A132839) such that: A132839(n) &lt;= 5*A132839(n-1) for n&gt;0 with A132839(0)=1.
 * @author Gregory Morse
 */
public class A132840 extends GreedyConvolutionPower {
  /** Construct the sequence. */
  public A132840() {
    super(5, 5, true);
  }
}
