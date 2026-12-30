package irvine.oeis.a224;

import java.util.stream.LongStream;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A224214 Number of nonnegative solutions to x^3 + y^3 &lt;= n^3.
 * @author Gregory Morse
 */
public class A224214 extends LambdaSequence {

  /** Construct the sequence. */
  public A224214() {
    super(0, n -> Z.valueOf(n).add(1).add(LongStream.rangeClosed(0, n).map(k -> Z.valueOf(n).pow(3).subtract(Z.valueOf(k).pow(3)).root(3).longValueExact()).sum()));
  }
}
