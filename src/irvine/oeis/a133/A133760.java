package irvine.oeis.a133;

import java.util.stream.LongStream;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a000.A000040;

/**
 * A133760 Sum of the number of divisors of the numbers between prime(n) and prime(n+1).
 * @author Gregory Morse
 */
public class A133760 extends Combiner {

  /** Construct the sequence. */
  public A133760() {
    super(1, new A000040(), new A000040().skip(), (p, q) ->
      LongStream.range(p.longValueExact() + 1, q.longValueExact())
        .mapToObj(Functions.SIGMA0::z).reduce(Z.ZERO, Z::add));
  }
}
