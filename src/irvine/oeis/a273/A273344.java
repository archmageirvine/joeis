package irvine.oeis.a273;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A273344 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having k levels. A level in a bargraph is a maximal sequence of two or more adjacent horizontal steps; it is preceded and followed by either an up step or a down step.
 * @author Gregory Morse
 */
public class A273344 extends BargraphTriangle {

  /** Construct the sequence. */
  public A273344() {
    super(2, 0, (s, t, h) -> s != t && (t == Step.UHHU || t == Step.UHHD || t == Step.DHHU || t == Step.DHHD) ? 1 : 0);
  }
}
