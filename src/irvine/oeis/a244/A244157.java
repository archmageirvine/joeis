package irvine.oeis.a244;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a239.A239903;

/**
 * A244157 a(n) = difference between n and the n-th Catalan restricted growth string [b_k, b_{k-1}, ..., b_2, b_1] (see A239903) when it is viewed as a simple numeral in Catalan Base: b_k*C(k) + b_{k-1}*C(k-1) + ... + b_2*C(2) +b_1*C(1). Here C(m) = A000108(m).
 * @author Gregory Morse
 */
public class A244157 extends A239903 {

  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    final int[] word = nextWord();
    Z res = mN;
    for (int k = 0; k < word.length; ++k) {
      res = res.subtract(Functions.CATALAN.z(word.length - k).multiply(word[k]));
    }
    return res;
  }
}
