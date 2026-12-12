package irvine.oeis.a331;

import java.util.function.Predicate;

import irvine.math.partition.SignatureFactorizations;
import irvine.oeis.PrimeSignatureFilterSequence;

/**
 * A331198 Numbers n with exactly three times as many factorizations (A001055) as strict factorizations (A045778).
 * @author Gregory Morse
 */
public class A331198 extends PrimeSignatureFilterSequence {

  private static Predicate<int[]> ratio() {
    final SignatureFactorizations all = new SignatureFactorizations(false);
    final SignatureFactorizations strict = new SignatureFactorizations(true);
    return e -> all.count(e).equals(strict.count(e).multiply(3));
  }

  /** Construct the sequence. */
  public A331198() {
    super(ratio());
  }
}
