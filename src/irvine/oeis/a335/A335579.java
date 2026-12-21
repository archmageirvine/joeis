package irvine.oeis.a335;

import java.util.Arrays;
import java.util.stream.LongStream;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a000.A000040;

/**
 * A335579 a(n) is the sum of all numbers that divide at least one of the composites between prime(n) and prime(n+1).
 * @author Gregory Morse
 */
public class A335579 extends Combiner {

  /** Construct the sequence. */
  public A335579() {
    super(2, new A000040().skip(), new A000040().skip(2), (p, q) ->
      LongStream.range(p.longValueExact() + 1, q.longValueExact())
        .mapToObj(k -> Jaguar.factor(k).divisors())
        .flatMap(Arrays::stream).distinct().reduce(Z.ZERO, Z::add));
  }
}
