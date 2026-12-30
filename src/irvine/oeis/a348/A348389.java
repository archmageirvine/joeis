package irvine.oeis.a348;

import java.util.stream.LongStream;

import irvine.math.z.Z;
import irvine.oeis.triangle.DivisorRows;

/**
 * A348389 Irregular triangle read by rows: row n gives for n &gt;= 2 a concatenation of the finite sequences of the multiples of k, larger than k and not exceeding n, for k = 1, 2, ..., floor(n/2).
 * @author Gregory Morse
 */
public class A348389 extends DivisorRows {

  /** Construct the sequence. */
  public A348389() {
    super(2, 2, n -> LongStream.rangeClosed(1, n / 2)
      .flatMap(k -> LongStream.rangeClosed(2, n / k).map(j -> k * j)).mapToObj(Z::valueOf).toArray(Z[]::new));
  }
}
