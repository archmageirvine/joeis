package irvine.oeis.a273;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A273901 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having k odd-length columns (n&gt;=2, k&gt;=0).
 * @author Gregory Morse
 */
public class A273901 extends BargraphTriangle {

  /** Construct the sequence. */
  public A273901() {
    super(2, 0, (s, t, h) -> (h & 1) == 1 && t != Step.UP && t != Step.DOWN ? 1 : 0);
  }
}
