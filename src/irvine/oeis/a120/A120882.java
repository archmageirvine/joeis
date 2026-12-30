package irvine.oeis.a120;

import java.util.stream.LongStream;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A120882 a(n) is the number of k's, for 1 &lt;= k &lt;= n, where gcd(k,floor(n/k)) = 1.
 * @author Gregory Morse
 */
public class A120882 extends LambdaSequence {

  /** Construct the sequence. */
  public A120882() {
    super(1, n -> Z.valueOf(LongStream.rangeClosed(1, n).filter(k -> Functions.GCD.l(k, n / k) == 1).count()));
  }
}
