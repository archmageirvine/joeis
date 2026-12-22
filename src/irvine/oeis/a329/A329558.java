package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.A005117;

/**
 * A329558 Product of primes indexed by the first n squarefree numbers.
 * @author Gregory Morse
 */
public class A329558 extends LambdaSequence {

  /** Construct the sequence. */
  public A329558() {
    this(DirectSequence.forceCreate(1, new A005117()));
  }

  private A329558(final DirectSequence a005117) {
    super(0, n ->
      Integers.SINGLETON.product(1, n, i -> Functions.PRIME.z(a005117.a(Z.valueOf(i)))));
  }
}
