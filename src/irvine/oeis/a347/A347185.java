package irvine.oeis.a347;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;
import irvine.oeis.cons.NestedRadical;

/**
 * A347185 Decimal expansion of (2 + (3 + (5 + (7 + ...)^(1/3))^(1/3))^(1/3))^(1/3), continued cube root map applied to primes.
 * to primes.
 * @author Gregory Morse
 */
public class A347185 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A347185() {
    super(new NestedRadical(k -> CR.valueOf(Functions.PRIME.z(k)), k -> Z.ONE, k -> 3,
      k -> Z.ONE.shiftLeft(2 * (k + 2))));
  }
}
