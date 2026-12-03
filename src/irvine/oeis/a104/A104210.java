package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a296.A296210;

/**
 * A104210 Positive integers divisible by at least 2 consecutive primes.
 * @author Gregory Morse
 */
public class A104210 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A104210() {
    super(1, 1, new A296210(), Z.ONE::equals);
  }
}
