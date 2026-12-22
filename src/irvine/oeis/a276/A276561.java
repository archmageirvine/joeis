package irvine.oeis.a276;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a164.A164089;

/**
 * A276561 For n-th odd prime prime(n) in binary form, a(n) is the decimal value of the bits in between the most significant and least significant bits which are both 1. Since there are no middle bits for odd_prime(1) = 3 = (11)_2, a(1) = 0.
 * @author Gregory Morse
 */
public class A276561 extends LambdaSequence {

  /** Construct the sequence. */
  public A276561() {
    this(DirectSequence.forceCreate(1, new A164089()));
  }

  private A276561(final DirectSequence a164089) {
    super(1, n -> a164089.a(Functions.PRIME.z(Z.valueOf(n).add(1))));
  }
}
