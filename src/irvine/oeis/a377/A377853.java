package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a378.A378175;

/**
 * A377853 Sum over all multiplicative partitions mu of n whose sum is also n (with factors &gt;= 1), of the encoding as Product_{j in mu} prime(j).
 * @author Gregory Morse
 */
public class A377853 extends LambdaSequence {

  /** Construct the sequence. */
  public A377853() {
    super(1, n -> A378175.row(n, true).stream().reduce(Z.ZERO, Z::add));
  }
}
