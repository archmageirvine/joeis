package irvine.oeis.a319;

import java.util.stream.LongStream;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319081 Number of primes of the form k^3 + n^2 for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A319081 extends LambdaSequence {

  /** Construct the sequence. */
  public A319081() {
    super(0, n -> Z.valueOf(LongStream.rangeClosed(0, n).filter(k -> Z.valueOf(k).pow(3).add(Z.valueOf(n).square()).isProbablePrime()).count()));
  }
}
