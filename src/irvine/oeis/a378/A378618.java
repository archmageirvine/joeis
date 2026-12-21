package irvine.oeis.a378;

import java.util.stream.LongStream;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a000.A000040;

/**
 * A378618 Sum of nonsquarefree numbers between prime(n) and prime(n+1).
 * @author Gregory Morse
 */
public class A378618 extends Combiner {

  /** Construct the sequence. */
  public A378618() {
    super(1, new A000040(), new A000040().skip(), (p, q) ->
      LongStream.range(p.longValueExact() + 1, q.longValueExact())
        .mapToObj(k -> Jaguar.factor(k).isSquareFree() ? Z.ZERO : Z.valueOf(k)).reduce(Z.ZERO, Z::add));
  }
}
