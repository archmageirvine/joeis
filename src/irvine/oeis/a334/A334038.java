package irvine.oeis.a334;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A334038 a(n) = Product_{p&lt;=n, p prime} binomial(n,p).
 * @author Gregory Morse
 */
public class A334038 extends LambdaSequence {

  /** Construct the sequence. */
  public A334038() {
    super(0, n ->
      Integers.SINGLETON.product(1, n,
        k -> Z.valueOf(k).isProbablePrime() ? Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(k)) : Z.ONE));
  }
}
