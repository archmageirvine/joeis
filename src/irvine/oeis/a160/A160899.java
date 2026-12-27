package irvine.oeis.a160;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A160899 a(n) = the smallest positive multiple of n that has exactly a prime number of 1's in its binary representation.
 * @author Gregory Morse
 */
public class A160899 extends LambdaSequence {

  /** Construct the sequence. */
  public A160899() {
    super(1, n -> {
      Z m = Z.valueOf(n);
      while (!Predicates.PRIME.is(m.bitCount())) {
        m = m.add(n);
      }
      return m;
    });
  }
}
