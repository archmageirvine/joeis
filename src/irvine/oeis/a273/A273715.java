package irvine.oeis.a273;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A273715 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having k peaks of width 1 (i.e., UHD configurations, where U=(0,1), H(1,0), D=(0,-1)), (n&gt;=2, k&gt;=0).
 * @author Gregory Morse
 */
public class A273715 extends BargraphTriangle {

  /** Construct the sequence. */
  public A273715() {
    super(2, 0, (s, t, h) -> s == Step.UHD && t == Step.DOWN ? 1 : 0);
  }
}
