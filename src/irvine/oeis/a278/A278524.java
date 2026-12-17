package irvine.oeis.a278;

import java.util.Arrays;

import irvine.factor.util.FactorSequence;
import irvine.factor.util.FactorUtils;
import irvine.math.z.Z;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LambdaSequence;

/**
 * A278524 a(n) = A046523(A250246(n)), where A046523(n) is the smallest number with same prime signature as n, and A250246 is permutation of natural numbers that maps the quasi-factorization based on the sieve of Eratosthenes to the ordinary one.
 * @author Gregory Morse
 */
public class A278524 extends LambdaSequence {

  /** Construct the sequence. */
  public A278524() {
    this(new EratosthenesFactorization());
  }

  private A278524(final EratosthenesFactorization model) {
    super(1, n -> {
      final FactorSequence fs = model.factors(Z.valueOf(n));
      final int[] signature = new int[fs.omega()];
      int k = 0;
      for (final Z p : fs.toZArray()) {
        signature[k++] = fs.getExponent(p);
      }
      Arrays.sort(signature);
      return FactorUtils.signatureToZ(signature);
    });
  }
}
