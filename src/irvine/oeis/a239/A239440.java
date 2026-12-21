package irvine.oeis.a239;

import java.util.stream.LongStream;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a000.A000040;

/**
 * A239440 The minimal value of A001414(i) where prime(n) &lt; i &lt; prime(n+1).
 * @author Gregory Morse
 */
public class A239440 extends Combiner {

  /** Construct the sequence. */
  public A239440() {
    super(2, new A000040().skip(), new A000040().skip(2), (p, q) ->
      LongStream.range(p.longValueExact() + 1, q.longValueExact())
        .mapToObj(Functions.SOPFR::z).min(Z::compareTo).get());
  }
}
