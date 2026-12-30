package irvine.oeis.a359;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a105.A105184;

/**
 * A359978 Prime numbers whose decimal representation can be split into two nonempty parts without leading 0, say x and y (in that order), and such that the concatenation of y and x yields a different prime number.
 * @author Gregory Morse
 */
public class A359978 extends A105184 {

  /** Construct the sequence. */
  public A359978() {
    super((x, y) -> !(y.toString() + x).equals(x.toString() + y) && Predicates.PRIME.is(new Z(y.toString() + x)), false, false);
  }
}
