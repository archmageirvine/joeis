package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A352745 a(n) is the number of Lyndon factors of the Fibonacci string of length n.
 * @author Gregory Morse
 */
public class A352745 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    // Put L1 = 01, U1 = 001, L(i+1) = Ui Li, U(i+1) = Ui L(i+1).
    // Since Ui < U(i+1) < L(i+1) < Li these are Lyndon words.
    // By concatenating F(n-1) F(n-2) and merging increasing neighbors:
    // F(2m+1) = L1 ... Lm 0; for m >= 3,
    // F(2m) = L1 ... L(m-1) U(m-2) ... U1 U1.
    ++mN;
    return Z.valueOf((mN & 1) == 1 ? mN / 2 + 1 : Math.max(1, mN - 2));
  }
}
