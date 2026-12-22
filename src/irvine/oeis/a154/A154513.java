package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a129.A129808;

/**
 * A154513 The prime(n)-th digit of the concatenated composites.
 * @author Gregory Morse
 */
public class A154513 extends LambdaSequence {

  /** Construct the sequence. */
  public A154513() {
    this(DirectSequence.forceCreate(1, new A129808()));
  }

  private A154513(final DirectSequence a129808) {
    super(1, n -> a129808.a(Functions.PRIME.z(n).add(1)));
  }
}
