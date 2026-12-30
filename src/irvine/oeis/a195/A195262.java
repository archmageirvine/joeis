package irvine.oeis.a195;

import irvine.oeis.a001.A001969;
import irvine.oeis.a190.A190270;

/**
 * A195262 G.f.: A(x) = Sum_{n&gt;=0} x^n*A(x)^A001969(n+1), where A001969 lists numbers with an even number of 1's in their binary expansion.
 * @author Gregory Morse
 */
public class A195262 extends A190270 {

  /** Construct the sequence. */
  public A195262() {
    super(new A001969().skip());
  }
}
