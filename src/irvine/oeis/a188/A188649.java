package irvine.oeis.a188;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A188649 Least common multiple of reversals of divisors of n in decimal representation.
 * @author Gregory Morse
 */
public class A188649 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A188649() {
    super(1, Z.ONE, Z::lcm, (n, d) -> Functions.REVERSE.z(d));
  }
}
