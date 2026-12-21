package irvine.oeis.a219;

import java.util.stream.LongStream;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A219842 Number of ways to write n as x+y (0&lt;x&lt;=y) with 2x*y+1 prime.
 * @author Gregory Morse
 */
public class A219842 extends LambdaSequence {

  /** Construct the sequence. */
  public A219842() {
    super(1, n -> Z.valueOf(LongStream.rangeClosed(1, n / 2).filter(x -> {
      final long y = n - x;
      return Predicates.PRIME.is(2 * x * y + 1);
    }).count()));
  }
}
