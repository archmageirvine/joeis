package irvine.oeis.a380;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a105.A105184;

/**
 * A380943 Primes written in decimal representation by the concatenation of primes p and q such that the concatenation of q and p also forms a prime.
 * @author Gregory Morse
 */
public class A380943 extends A105184 {

  /** Construct the sequence. */
  public A380943() {
    super((x, y) -> Predicates.PRIME.is(x) && Predicates.PRIME.is(y) && Predicates.PRIME.is(new Z(y.toString() + x)), false, false);
  }
}
