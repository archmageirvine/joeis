package irvine.oeis.a231;

import java.util.stream.LongStream;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A231635 Number of ways to write n = x + y with 0 &lt; x &lt;= y such that lcm(x, y) + 1 is prime.
 * @author Gregory Morse
 */
public class A231635 extends LambdaSequence {

  /** Construct the sequence. */
  public A231635() {
    super(1, n -> Z.valueOf(LongStream.rangeClosed(1, n / 2).filter(x -> {
      final long y = n - x;
      return Predicates.PRIME.is(Functions.LCM.l(x, y) + 1);
    }).count()));
  }
}
