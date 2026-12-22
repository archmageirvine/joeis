package irvine.oeis.a293;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A293464 a(n) = Sum_{k=0..n} (-1)^k * 2^k * p(k), where p(k) is the partition function A000041.
 * @author Gregory Morse
 */
public class A293464 extends LambdaSequence {

  /** Construct the sequence. */
  public A293464() {
    super(0, n ->
      Integers.SINGLETON.sum(0, n, k -> Z.valueOf(-1).pow(k).multiply(Z.ONE.shiftLeft(k))
        .multiply(Functions.PARTITIONS.z(k))));
  }
}
