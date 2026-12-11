package irvine.oeis.a129;

import irvine.oeis.base.PathAreaTriangle;

/**
 * A129181 Triangle read by rows: T(n,k) is the number of Motzkin paths of length n such that the area between the x-axis and the path is k (n&gt;=0; 0&lt;=k&lt;=floor(n^2/4)).
 * @author Gregory Morse
 */
public class A129181 extends PathAreaTriangle {

  /** Construct the sequence. */
  public A129181() {
    super(1, false, Weight.AREA, n -> n * n / 4);
  }
}
