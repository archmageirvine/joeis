package irvine.oeis.a273;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A273903 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having k even-length columns (n&gt;=2,k&gt;=0).
 * @author Gregory Morse
 */
public class A273903 extends BargraphTriangle {

  /** Construct the sequence. */
  public A273903() {
    super(2, 0, (s, t, h) -> (h & 1) == 0 && t != Step.UP && t != Step.DOWN ? 1 : 0);
  }
}
