package irvine.oeis.a112;

import irvine.oeis.a110.A110738;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A112668 Triangle read by rows: row n gives an n-term geometric progression with first term 1 such that the sum of the n terms is a multiple of n.
 * @author Gregory Morse
 */
public class A112668 extends LambdaTriangle {

  /** Construct the sequence. */
  public A112668() {
    super(1, 1, 1, (n, k) -> A110738.ratio(n).pow(k - 1));
  }
}
