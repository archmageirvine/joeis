package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A122933 a(n)-th prime is equal to the sum_{i=1..k} pi(i) for some k (cf. A000720).
 * @author Gregory Morse
 */
public class A122933 extends LambdaSequence {

  /** Construct the sequence. */
  public A122933() {
    this(DirectSequence.forceCreate(1, new A122516()));
  }

  private A122933(final DirectSequence a122516) {
    super(1, n -> Functions.PRIME_PI.z(a122516.a(Z.valueOf(n))));
  }
}
