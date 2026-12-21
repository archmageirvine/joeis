package irvine.oeis.a273;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A273896 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having k UHU configurations, where U=(0,1), H(1,0); (n&gt;=2, k&gt;=0).
 * @author Gregory Morse
 */
public class A273896 extends BargraphTriangle {

  /** Construct the sequence. */
  public A273896() {
    super(2, 0, (s, t, h) -> s == Step.UHU && t == Step.UP ? 1 : 0);
  }
}
