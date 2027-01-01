package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A176175 Numbers k such that (2^(k-1) mod k) = number of prime divisors of k (counted with multiplicity).
 * @author Gregory Morse
 */
public class A176175 extends FilterSequence {

  /** Construct the sequence. */
  public A176175() {
    super(1, new A000027(), k -> Z.TWO.modPow(k.subtract(1), k).equals(Functions.BIG_OMEGA.z(k)));
  }
}
