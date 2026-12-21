package irvine.oeis.a273;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A273717 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having k L-shaped corners (n&gt;=2, k&gt;=0).
 * @author Gregory Morse
 */
public class A273717 extends BargraphTriangle {

  /** Construct the sequence. */
  public A273717() {
    super(2, 0, (s, t, h) -> s == Step.DOWN && t != Step.DOWN ? 1 : 0);
  }
}
