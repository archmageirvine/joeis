package irvine.oeis.a357;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A357299 a(n) is the number of divisors of n whose first digit equals the first digit of n.
 * @author Gregory Morse
 */
public class A357299 extends LambdaSequence {

  /** Construct the sequence. */
  public A357299() {
    super(1, n ->
      Integers.SINGLETON.sumdiv(n,
        i -> Z.valueOf(Z.valueOf(i).toString().charAt(0) - '0').equals(Z.valueOf(Z.valueOf(n).toString().charAt(0) - '0')) ? Z.ONE : Z.ZERO));
  }
}
