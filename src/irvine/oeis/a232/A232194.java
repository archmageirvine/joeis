package irvine.oeis.a232;

import java.util.stream.LongStream;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A232194 Number of ways to write n = x + y (x, y &gt; 0) with n*x + y and n*y - x both prime.
 * @author Gregory Morse
 */
public class A232194 extends LambdaSequence {

  /** Construct the sequence. */
  public A232194() {
    super(1, n -> Z.valueOf(LongStream.range(1, n).filter(x -> {
      final long y = n - x;
      return Predicates.PRIME.is(n * x + y) && Predicates.PRIME.is(n * y - x);
    }).count()));
  }
}
