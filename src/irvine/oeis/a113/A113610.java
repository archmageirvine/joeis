package irvine.oeis.a113;

import java.util.stream.LongStream;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a000.A000040;

/**
 * A113610 Sum of digits of all composite numbers between prime(n) and prime(n+1).
 * @author Gregory Morse
 */
public class A113610 extends Combiner {

  /** Construct the sequence. */
  public A113610() {
    super(1, new A000040(), new A000040().skip(), (p, q) ->
      LongStream.range(p.longValueExact() + 1, q.longValueExact())
        .mapToObj(Functions.DIGIT_SUM::z).reduce(Z.ZERO, Z::add));
  }
}
