package irvine.oeis.a347;

import java.util.HashSet;
import java.util.Set;

import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A347709 Number of distinct rational numbers of the form x * z / y for some factorization x * y * z = n, 1 &lt; x &lt;= y &lt;= z.
 * @author Gregory Morse
 */
public class A347709 extends LambdaSequence {

  /** Construct the sequence. */
  public A347709() {
    super(1, n -> {
      // The quotient is n / y^2, so distinct middle factors suffice.
      final Set<Z> middle = new HashSet<>();
      return FactorizationProfile.sum(Z.valueOf(n), parts -> {
        return parts.size() == 3 && middle.add(parts.get(1)) ? Z.ONE : Z.ZERO;
      });
    });
  }
}
