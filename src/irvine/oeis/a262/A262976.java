package irvine.oeis.a262;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A262976 Number of ordered ways to write n as 2^x + y^2 + pi(z^2) with x &gt;= 0, y &gt;= 0 and z &gt; 0, where pi(m) denotes the number of primes not exceeding m.
 * @author Gregory Morse
 */
public class A262976 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A262976() {
    super(1,
      k -> Z.TWO.pow(k),
      Z::square,
      k -> Functions.PRIME_PI.z(k.add(1).square()));
  }
}
