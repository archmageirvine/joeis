package irvine.oeis.a228;

import java.util.stream.LongStream;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A228431 Number of ordered ways to write n = x + y (x, y &gt; 0) with p(3, x) + p(6, y) prime, where p(3, k) denotes the triangular number k*(k+1)/2 and p(6, k) denotes the hexagonal number k*(2*k-1) = p(3, 2*k-1).
 * @author Gregory Morse
 */
public class A228431 extends LambdaSequence {

  /** Construct the sequence. */
  public A228431() {
    super(1, n -> Z.valueOf(LongStream.range(1, n).filter(x -> {
      final long y = n - x;
      return Predicates.PRIME.is(x * (x + 1) / 2 + y * (2 * y - 1));
    }).count()));
  }
}
