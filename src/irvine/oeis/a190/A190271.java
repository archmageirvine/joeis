package irvine.oeis.a190;

import irvine.oeis.a001.A001952;

/**
 * A190271 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*A(x)^A001952(n), where A001952(n) = [n*(2+sqrt(2))].
 * @author Gregory Morse
 */
public class A190271 extends A190270 {

  /** Construct the sequence. */
  public A190271() {
    super(new A001952());
  }
}
