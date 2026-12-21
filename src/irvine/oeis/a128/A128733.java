package irvine.oeis.a128;

import irvine.oeis.triangle.SkewDyckTriangle;

/**
 * A128733 Triangle read by rows: T(n,k) is the number of skew Dyck paths of semilength n having k LD's (n&gt;=0; 0&lt;=k&lt;=floor((n-1)/2)).
 * @author Gregory Morse
 */
public class A128733 extends SkewDyckTriangle {

  /** Construct the sequence. */
  public A128733() {
    super(0, 1, n -> (n - 1) / 2, "LD");
  }
}
