package irvine.oeis.a273;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A273719 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having k horizontal steps in the peaks (n&gt;=2, k&gt;=1).
 * @author Gregory Morse
 */
public class A273719 extends BargraphTriangle {

  /** Construct the sequence. */
  public A273719() {
    super(2, 1, (s, t, h) -> t == Step.UHD || t == Step.UHHD ? 1 : 0);
  }
}
