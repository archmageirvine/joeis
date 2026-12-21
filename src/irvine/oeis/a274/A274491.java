package irvine.oeis.a274;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A274491 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having k horizontal segments of length 1 (n&gt;=2, k&gt;=0). By a horizontal segment of length 1 we mean a horizontal step that is not adjacent to any other horizontal step.
 * @author Gregory Morse
 */
public class A274491 extends BargraphTriangle {

  /** Construct the sequence. */
  public A274491() {
    super(2, 0, (s, t, h) -> (s == Step.UHU || s == Step.UHD || s == Step.DHU || s == Step.DHD) && (t == Step.UP || t == Step.DOWN) ? 1 : 0);
  }
}
