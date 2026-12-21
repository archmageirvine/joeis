package irvine.oeis.a273;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A273713 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having k doublerises (n&gt;=2, k&gt;=0). A doublerise in a bargraph is any pair of adjacent up steps.
 * @author Gregory Morse
 */
public class A273713 extends BargraphTriangle {

  /** Construct the sequence. */
  public A273713() {
    super(2, 0, (s, t, h) -> s == Step.UP && t == Step.UP ? 1 : 0);
  }
}
