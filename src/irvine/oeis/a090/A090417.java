package irvine.oeis.a090;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A090417 Primes of the form floor(2*Pi*n/(e*log(n))).
 * @author Gregory Morse
 */
public class A090417 extends LambdaSequence {

  /** Construct the sequence. */
  public A090417() {
    super(1, n -> Functions.PRIME.z(Z.valueOf(n).add(3)));
  }
}
