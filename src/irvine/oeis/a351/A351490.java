package irvine.oeis.a351;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A351490 Irregular triangle read by rows: T(n,k) is the minimum number of alphabetic symbols in a regular expression for the k lexicographically first palindromes of odd length 2*n-1 over a binary alphabet, n &gt;= 1, 1 &lt;= k &lt;= 2^n.
 * @author Gregory Morse
 */
public class A351490 extends LambdaSequence {

  /** Construct the sequence. */
  public A351490() {
    super(1, n -> {
      final long t = n + 1;
      final long k = t - Long.highestOneBit(t);
      return Z.valueOf(k).multiply(3).add(2L * (63 - Long.numberOfLeadingZeros(t) - Long.bitCount(k)) - 1);
    });
  }
}
