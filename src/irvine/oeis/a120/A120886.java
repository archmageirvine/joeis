package irvine.oeis.a120;

import java.util.stream.LongStream;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A120886 a(n) = number of k's with 1 &lt;= k &lt;= n where gcd(k,ceiling(n/k)) &gt; 1.
 * @author Gregory Morse
 */
public class A120886 extends LambdaSequence {

  /** Construct the sequence. */
  public A120886() {
    super(1, n -> Z.valueOf(LongStream.rangeClosed(1, n).filter(k -> Functions.GCD.l(k, (n - 1) / k + 1) > 1).count()));
  }
}
