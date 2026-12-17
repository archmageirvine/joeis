package irvine.oeis.a168;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * A168349 Numbers of the form a^b + c^d where a, b, c and d are the first 4 primes.
 * @author Georg Fischer
 */
public class A168349 extends FiniteSequence {

  protected A168349(final boolean difference) {
    super(1, FINITE, values(difference));
  }

  private static TreeSet<Z> values(final boolean difference) {
    final TreeSet<Z> res = new TreeSet<>();
    final Permutation perm = new Permutation(new int[] {2, 3, 5, 7});
    int[] p;
    while ((p = perm.next()) != null) {
      final Z x = Z.valueOf(p[0]).pow(p[1]);
      final Z y = Z.valueOf(p[2]).pow(p[3]);
      res.add(difference ? x.subtract(y).abs() : x.add(y));
    }
    return res;
  }

  /** Construct the sequence. */
  public A168349() {
    this(false);
  }
}
