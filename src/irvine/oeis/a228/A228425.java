package irvine.oeis.a228;

import java.util.stream.LongStream;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A228425 Number of ways to write n = x + y (x, y &gt; 0) with x*(x+1)/2 + y^2 prime.
 * @author Gregory Morse
 */
public class A228425 extends LambdaSequence {

  /** Construct the sequence. */
  public A228425() {
    super(1, n -> Z.valueOf(LongStream.range(1, n).filter(x -> {
      final long y = n - x;
      return Predicates.PRIME.is(x * (x + 1) / 2 + y * y);
    }).count()));
  }
}
