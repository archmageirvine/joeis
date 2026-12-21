package irvine.oeis.a273;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A273721 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having k valleys of width 1 (i.e., DHU configurations, where U=(0,1), H=(1,0), D=(0,-1)), (n&gt;=2, k&gt;=0).
 * @author Gregory Morse
 */
public class A273721 extends BargraphTriangle {

  /** Construct the sequence. */
  public A273721() {
    super(2, 0, (s, t, h) -> s == Step.DHU && t == Step.UP ? 1 : 0);
  }
}
