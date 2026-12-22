package irvine.oeis.a375;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A375277 a(n) = n! (mod nextprime(n)).
 * @author Gregory Morse
 */
public class A375277 extends LambdaSequence {

  /** Construct the sequence. */
  public A375277() {
    super(0, n -> Functions.FACTORIAL.z(n).mod(Functions.NEXT_PRIME.z(Z.valueOf(n))));
  }
}
