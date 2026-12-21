package irvine.oeis.a273;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A273349 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having k level steps (n&gt;=2,k&gt;=0). A level step in a bargraph is any pair of adjacent horizontal steps at the same height.
 * @author Gregory Morse
 */
public class A273349 extends BargraphTriangle {

  /** Construct the sequence. */
  public A273349() {
    super(2, 0, (s, t, h) -> t == Step.UHHU || t == Step.UHHD || t == Step.DHHU || t == Step.DHHD ? 1 : 0);
  }
}
