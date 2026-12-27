package irvine.oeis.a334;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a267.A267124;

/**
 * A334882 Numbers k such that k and k+2 are both primitive practical numbers (A267124).
 * @author Gregory Morse
 */
public class A334882 extends FilterSequence {

  /** Construct the sequence. */
  public A334882() {
    super(1, new A267124(), k -> {
      final Z p = k.add(2);
      return Predicates.PRACTICAL.is(p) && A267124.isPrimitivePractical(p);
    });
  }
}
