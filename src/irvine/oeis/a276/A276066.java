package irvine.oeis.a276;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A276066 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having a total of k double rises and double falls (n&gt;=2,k&gt;=0). A double rise (fall) in a bargraph is any pair of adjacent up (down) steps.
 * @author Gregory Morse
 */
public class A276066 extends BargraphTriangle {

  /** Construct the sequence. */
  public A276066() {
    super(2, 0, (s, t, h) -> s == t && (t == Step.UP || t == Step.DOWN) ? 1 : 0);
  }
}
