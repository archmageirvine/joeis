package irvine.oeis.a140;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A140114 Number of semiprimes strictly between n^2 and (n+1)^2.
 * @author Gregory Morse
 */
public class A140114 extends LambdaSequence {

  /** Construct the sequence. */
  public A140114() {
    super(0, n ->
      Integers.SINGLETON.sum(Z.valueOf(n).square().add(1).longValueExact(), Z.valueOf(n).square().add(Z.TWO
        .multiply(n)).longValueExact(), k -> Functions.BIG_OMEGA.z(k).equals(Z.TWO) ? Z.ONE : Z.ZERO));
  }
}
