package irvine.oeis.a266;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A266194 Products of pairs made by match-making permutation: a(n) = A266195(n) * A266195(n+1).
 * @author Gregory Morse
 */
public class A266194 extends LambdaSequence {

  /** Construct the sequence. */
  public A266194() {
    this(DirectSequence.forceCreate(1, new A266195()));
  }

  private A266194(final DirectSequence a266195) {
    super(1, n -> a266195.a(Z.valueOf(n)).multiply(a266195.a(Z.valueOf(n).add(1))));
  }
}
