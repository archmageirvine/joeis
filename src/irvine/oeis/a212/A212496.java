package irvine.oeis.a212;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A212496 a(n) = Sum_{k=1..n} (-1)^(k-Omega(k)) with Omega(k) the total number of prime factors of k (counted with multiplicity).
 * @author Gregory Morse
 */
public class A212496 extends LambdaSequence {

  /** Construct the sequence. */
  public A212496() {
    super(1, n ->
      Integers.SINGLETON.sum(1, n, k -> Z.valueOf(-1).pow(Functions.BIG_OMEGA.z(k).add(k))));
  }
}
