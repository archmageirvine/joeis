package irvine.oeis.a272;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A272305 Upper bound for the number of 1-1 directly conformal maps which a multiply-connected plane region of finite connectivity n &gt;2 admits onto itself.
 * @author Gregory Morse
 */
public class A272305 extends LambdaSequence {

  /** Construct the sequence. */
  public A272305() {
    super(3, n ->
      Z.valueOf(n).equals(Z.FOUR) ? Z.valueOf(12) : ((Z.valueOf(n).equals(Z.SIX) || Z.valueOf(n).equals(Z.EIGHT)) ? Z.valueOf(24) : ((Z.valueOf(n).equals(Z.valueOf(12)) || Z.valueOf(n).equals(Z.valueOf(20))) ? Z.valueOf(60) : Z.TWO.multiply(n))));
  }
}
