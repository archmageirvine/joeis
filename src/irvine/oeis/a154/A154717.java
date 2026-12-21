package irvine.oeis.a154;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a007.A007304;

/**
 * A154717 Products of three distinct happy primes A035497.
 * @author Gregory Morse
 */
public class A154717 extends FilterSequence {

  /** Construct the sequence. */
  public A154717() {
    super(1, new A007304(), n -> Arrays.stream(Jaguar.factor(n).toZArray()).allMatch(Predicates.HAPPY::is));
  }
}
