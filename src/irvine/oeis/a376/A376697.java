package irvine.oeis.a376;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A376697 Number of binary words of length 2^n-1 with at least n "0" between any two "1" digits.
 * @author Gregory Morse
 */
public class A376697 extends LambdaSequence {

  /** Construct the sequence. */
  public A376697() {
    super(0, n ->
      Integers.SINGLETON.sum(0, new Q(Z.ONE.shiftLeft(n).subtract(2), Z.valueOf(n)
        .add(1)).floor().longValueExact(), i -> Functions.BINOMIAL.z(Z.ONE.shiftLeft(n)
        .subtract(Z.valueOf(n).multiply(i)).subtract(1), Z.valueOf(i).add(1))).add(1));
  }
}
