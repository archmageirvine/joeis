package irvine.oeis.a273;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A273346 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having area k (n&gt;=2, k&gt;=1).
 * @author Gregory Morse
 */
public class A273346 extends BargraphTriangle {

  /** Construct the sequence. */
  public A273346() {
    super(2, 1, (s, t, h) -> t != Step.UP && t != Step.DOWN ? h : 0);
  }
}
