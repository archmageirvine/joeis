package irvine.oeis.a308;

import java.util.stream.LongStream;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a000.A000040;

/**
 * A308485 a(n) is the sum of the integer logs of all integers strictly between prime(n) and prime(n+1).
 * @author Gregory Morse
 */
public class A308485 extends Combiner {

  /** Construct the sequence. */
  public A308485() {
    super(1, new A000040(), new A000040().skip(), (p, q) ->
      LongStream.range(p.longValueExact() + 1, q.longValueExact())
        .mapToObj(Functions.SOPFR::z).reduce(Z.ZERO, Z::add));
  }
}
