package irvine.oeis.a302;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;

/**
 * A302496 Products of distinct primes of prime-power index.
 * @author Gregory Morse
 */
public class A302496 extends FilterSequence {

  /** Construct the sequence. */
  public A302496() {
    super(1, new A005117(), k -> Arrays.stream(Jaguar.factor(k).toZArray()).allMatch(p -> p.equals(Z.TWO) || Predicates.PRIME_POWER.is(Functions.PRIME_PI.z(p))));
  }
}
