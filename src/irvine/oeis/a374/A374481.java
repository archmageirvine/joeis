package irvine.oeis.a374;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a347.A347381;

/**
 * A374481 The distance from prime(n) to the nearest common ancestor of prime(n) and 1+prime(n) in the Doudna-tree (A005940).
 * (A005940).
 * @author Gregory Morse
 */
public class A374481 extends LambdaSequence {

  /** Construct the sequence. */
  public A374481() {
    this(new A347381());
  }

  private A374481(final A347381 distance) {
    super(1, n -> distance.a(Functions.PRIME.z(n)));
  }
}
