package irvine.oeis.a126;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A126083 a(n) = numerator of H(n) taken mod n, where H(n) = Sum_{k=1..n} 1/k is the n-th harmonic number.
 * @author Gregory Morse
 */
public class A126083 extends LambdaSequence {

  /** Construct the sequence. */
  public A126083() {
    super(1, n -> Functions.HARMONIC.q(n).num().mod(Z.valueOf(n)));
  }
}
