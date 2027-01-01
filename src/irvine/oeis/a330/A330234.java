package irvine.oeis.a330;

import java.util.Arrays;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.Permutation;

/**
 * A330234 Number of achiral factorizations of n into factors &gt; 1.
 * @author Gregory Morse
 */
public class A330234 extends LambdaSequence {

  private static boolean accept(final List<Z> f, final Z[] primes, final boolean chiral) {
    final FactorSequence[] factors = f.stream().map(Jaguar::factor).toArray(FactorSequence[]::new);
    final Permutation perm = new Permutation(primes.length);
    perm.next(); // Skip the identity
    int[] pi;
    while ((pi = perm.next()) != null) {
      final Z[] image = new Z[f.size()];
      for (int i = 0; i < image.length; ++i) {
        image[i] = Z.ONE;
        for (int j = 0; j < primes.length; ++j) {
          image[i] = image[i].multiply(primes[pi[j]].pow(factors[i].getExponent(primes[j])));
        }
      }
      Arrays.sort(image);
      if (f.equals(Arrays.asList(image)) == chiral) {
        return false;
      }
    }
    return true;
  }

  /**
   * Construct the sequence.
   * @param chiral require the stabilizer to be trivial instead of the full group
   */
  protected A330234(final boolean chiral) {
    super(1, n -> {
      final Z[] primes = Jaguar.factor(n).toZArray();
      return FactorizationProfile.sum(Z.valueOf(n), f -> accept(f, primes, chiral) ? Z.ONE : Z.ZERO);
    });
  }

  /** Construct the sequence. */
  public A330234() {
    this(false);
  }
}
