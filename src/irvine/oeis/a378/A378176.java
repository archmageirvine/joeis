package irvine.oeis.a378;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A378176 Sum over all multiplicative partitions mu of n (with factors &gt; 1) of the encoding as Product_{j in mu} prime(j).
 * @author Gregory Morse
 */
public class A378176 extends LambdaSequence {

  /** Construct the sequence. */
  public A378176() {
    super(1, n -> A378175.row(n, false).stream().reduce(Z.ZERO, Z::add));
  }
}
