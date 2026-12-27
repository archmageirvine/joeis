package irvine.oeis.a211;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A211191 List of odd values of k for which k^2+4 has a factor that is a square number larger than 1.
 * @author Gregory Morse
 */
public class A211191 extends FilterSequence {

  /** Construct the sequence. */
  public A211191() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(11)), n -> !Predicates.SQUARE_FREE.is(n.square().add(4)));
  }
}
