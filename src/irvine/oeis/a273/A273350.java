package irvine.oeis.a273;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A273350 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having k up steps (n &gt;= 2, k &gt;= 1).
 * @author Gregory Morse
 */
public class A273350 extends BargraphTriangle {

  /** Construct the sequence. */
  public A273350() {
    super(2, 1, (s, t, h) -> t == Step.DOWN ? 1 : 0);
  }
}
