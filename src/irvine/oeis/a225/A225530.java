package irvine.oeis.a225;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A225530 Number of ordered pairs (i,j) with i,j &gt;= 0, i + j = n and gcd(i,j) &lt;= 1.
 * @author Gregory Morse
 */
public class A225530 extends LambdaSequence {

  /** Construct the sequence. */
  public A225530() {
    super(0, n -> n < 2 ? Z.valueOf(n + 1) : Functions.PHI.z(n));
  }
}
