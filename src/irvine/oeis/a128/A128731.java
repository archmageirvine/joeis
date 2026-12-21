package irvine.oeis.a128;

import irvine.oeis.triangle.SkewDyckTriangle;

/**
 * A128731 Triangle read by rows: T(n,k) is the number of skew Dyck paths of semilength n having k DL's (n&gt;=0; 0&lt;=k&lt;=floor(n/2)).
 * @author Gregory Morse
 */
public class A128731 extends SkewDyckTriangle {

  /** Construct the sequence. */
  public A128731() {
    super(0, 0, n -> n / 2, "DL");
  }
}
