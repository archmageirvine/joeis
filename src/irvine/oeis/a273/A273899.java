package irvine.oeis.a273;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A273899 Triangle read by rows: for n&gt;=1, 0&lt;=k&lt;=n-1, T(n,k) is the number of bargraphs of semiperimeter n having k columns of length 1.
 * @author Gregory Morse
 */
public class A273899 extends BargraphTriangle {

  /** Construct the sequence. */
  public A273899() {
    super(1, 0, (s, t, h) -> h == 1 && t != Step.UP && t != Step.DOWN ? 1 : 0);
  }
}
