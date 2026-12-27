package irvine.oeis.a111;

import irvine.oeis.triangle.ReversedRowTriangle;

/**
 * A111127 Triangle read by rows: T(k,s)=(2k-1)(2k+1)binomial(2k-s-1,2k-2s-1)/(2k-2s+1); k&gt;=1, 0&lt;=s&lt;=k-1.
 * @author Gregory Morse
 */
public class A111127 extends ReversedRowTriangle {

  /** Construct the sequence. */
  public A111127() {
    super(new A111126());
  }
}
