package irvine.oeis.a276;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A276983 Semiprimes n such that n-1 or n+1 is prime.
 * @author Gregory Morse
 */
public class A276983 extends FilterSequence {

  /** Construct the sequence. */
  public A276983() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n).equals(Z.valueOf(2)) && (n.add(1).isProbablePrime() || n
        .subtract(1).isProbablePrime()));
  }
}
