package irvine.oeis.a228;

import java.util.stream.LongStream;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A228428 Number of ways to write n = x + y (x, y &gt; 0) with p(99, x) + p(100, y) prime, where p(m, k) denotes the m-gonal number (m-2)*k*(k-1)/2 + k.
 * @author Gregory Morse
 */
public class A228428 extends LambdaSequence {

  /** Construct the sequence. */
  public A228428() {
    super(1, n -> Z.valueOf(LongStream.range(1, n).filter(x -> {
      final long y = n - x;
      return Predicates.PRIME.is(97 * x * (x - 1) / 2 + 49 * y * (y - 1) + n);
    }).count()));
  }
}
