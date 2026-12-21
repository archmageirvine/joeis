package irvine.oeis.a218;

import java.util.stream.LongStream;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A218654 Number of ways to write n as x+y with 0&lt;x&lt;=y and x^2+3xy+y^2 prime.
 * @author Gregory Morse
 */
public class A218654 extends LambdaSequence {

  /** Construct the sequence. */
  public A218654() {
    super(1, n -> Z.valueOf(LongStream.rangeClosed(1, n / 2).filter(x -> {
      final long y = n - x;
      return Predicates.PRIME.is(n * n + x * y);
    }).count()));
  }
}
