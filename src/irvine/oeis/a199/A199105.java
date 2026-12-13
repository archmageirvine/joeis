package irvine.oeis.a199;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A199105 Numbers k such that lambda(k) &lt; A011773(k) &lt; phi(k), where lambda is the Carmichael reduced totient function and phi the Euler totient function.
 * @author Gregory Morse
 */
public class A199105 extends FilterSequence {

  /** Construct the sequence. */
  public A199105() {
    super(new A000027(), k -> {
      final Z variant = Functions.CARMICHAEL_LAMBDA_VARIANT.z(k);
      return Functions.CARMICHAEL_LAMBDA.z(k).compareTo(variant) < 0 && variant.compareTo(Functions.PHI.z(k)) < 0;
    });
  }
}
