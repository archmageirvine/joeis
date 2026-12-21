package irvine.oeis.a271;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A271942 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having width k (n&gt;=2, k&gt;=1).
 * @author Gregory Morse
 */
public class A271942 extends BargraphTriangle {

  /** Construct the sequence. */
  public A271942() {
    super(2, 1, (s, t, h) -> t != Step.UP && t != Step.DOWN ? 1 : 0);
  }
}
