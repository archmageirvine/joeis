package irvine.oeis.a116;

import java.util.stream.LongStream;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a000.A000040;

/**
 * A116127 Number of numbers that are congruent to {2, 4} mod 6 between prime(n) and prime(n+1) inclusive.
 * @author Gregory Morse
 */
public class A116127 extends Combiner {

  /** Construct the sequence. */
  public A116127() {
    super(1, new A000040(), new A000040().skip(), (p, q) ->
      Z.valueOf(LongStream.rangeClosed(p.longValueExact(), q.longValueExact()).filter(k -> k % 6 == 2 || k % 6 == 4).count()));
  }
}
