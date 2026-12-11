package irvine.oeis.a103;

import irvine.math.group.PrimitiveRoots;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A103336 Numbers whose largest primitive root (A046146) is not prime.
 * @author Gregory Morse
 */
public class A103336 extends FilterSequence {

  /** Construct the sequence. */
  public A103336() {
    super(1, new LambdaSequence(1, Z::valueOf), A103336::accept);
  }

  private static boolean accept(final Z n) {
    if (n.isOne()) {
      return true;
    }
    final long root = new PrimitiveRoots(n.longValueExact()).greatest(r -> true);
    return root > 0 && !Predicates.PRIME.is(root);
  }
}
