package irvine.oeis.a278;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A278134 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having k horizontal steps in the valleys (n&gt;=2, k&gt;=0).
 * @author Gregory Morse
 */
public class A278134 extends BargraphTriangle {

  /** Construct the sequence. */
  public A278134() {
    super(2, 0, (s, t, h) -> t == Step.DHU || t == Step.DHHU ? 1 : 0);
  }
}
