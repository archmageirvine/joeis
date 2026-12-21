package irvine.oeis.a274;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A274486 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having k horizontal segments (n&gt;=2, k&gt;=1). A horizontal segment is a maximal sequence of adjacent horizontal steps (1,0).
 * @author Gregory Morse
 */
public class A274486 extends BargraphTriangle {

  /** Construct the sequence. */
  public A274486() {
    super(2, 1, (s, t, h) -> t == Step.UHU || t == Step.UHD || t == Step.DHU || t == Step.DHD ? 1 : 0);
  }
}
