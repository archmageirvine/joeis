package irvine.oeis.a091;

import java.util.stream.LongStream;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A091182 Number of ways to write n = x + y (x &gt;= y &gt; 0) with xy - 1 and xy + 1 both prime.
 * @author Gregory Morse
 */
public class A091182 extends LambdaSequence {

  /** Construct the sequence. */
  public A091182() {
    super(1, n -> Z.valueOf(LongStream.rangeClosed(1, n / 2).filter(x -> {
      final long y = n - x;
      return Predicates.PRIME.is(x * y - 1) && Predicates.PRIME.is(x * y + 1);
    }).count()));
  }
}
