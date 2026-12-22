package irvine.oeis.a134;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A134100 Primes p &gt; 3 such that neither p-2 nor p-4 are prime.
 * @author Gregory Morse
 */
public class A134100 extends FilterSequence {

  /** Construct the sequence. */
  public A134100() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(5)), n ->
      n.isProbablePrime() && (!n.subtract(2).isProbablePrime()) && (!n.subtract(4).isProbablePrime()));
  }
}
