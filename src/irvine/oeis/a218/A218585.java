package irvine.oeis.a218;

import java.util.stream.LongStream;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A218585 Number of ways to write n as x+y with 0&lt;x&lt;=y and x^2+xy+y^2 prime.
 * @author Gregory Morse
 */
public class A218585 extends LambdaSequence {

  /** Construct the sequence. */
  public A218585() {
    super(1, n -> Z.valueOf(LongStream.rangeClosed(1, n / 2).filter(x -> {
      final long y = n - x;
      return Predicates.PRIME.is(n * n - x * y);
    }).count()));
  }
}
