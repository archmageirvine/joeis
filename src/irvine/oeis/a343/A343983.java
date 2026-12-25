package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A343983 Numbers k such that Sum_{j|k} j^j == 1 (mod k).
 * @author Gregory Morse
 */
public class A343983 extends FilterSequence {

  /** Construct the sequence. */
  public A343983() {
    super(1, new LambdaSequence(1, Z::valueOf), k -> is(k.longValueExact()));
  }

  private static boolean is(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d -> d.modPow(d, Z.valueOf(n))).subtract(Z.ONE).mod(Z.valueOf(n)).compareTo(Z.ZERO) == 0;
  }
}
