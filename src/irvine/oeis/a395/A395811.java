package irvine.oeis.a395;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.DivisorFoldSequence;

/**
 * A395811 Number of Fibonacci divisors of n that are at most sqrt(n).
 * @author Gregory Morse
 */
public class A395811 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A395811() {
    super(1, Z.ZERO, Z::add, (n, d) -> d.square().compareTo(n) <= 0 && Predicates.FIBONACCI.is(d) ? Z.ONE : Z.ZERO);
  }
}
