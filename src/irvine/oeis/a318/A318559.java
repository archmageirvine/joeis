package irvine.oeis.a318;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A318559 Number of combinatory separations of the multiset of prime factors of n.
 * @author Gregory Morse
 */
public class A318559 extends LambdaSequence {

  /** Construct the sequence. */
  public A318559() {
    super(1, n -> {
      final Set<Map<List<Integer>, Integer>> types = new HashSet<>();
      return FactorizationProfile.sum(Z.valueOf(n), parts -> {
        final Map<List<Integer>, Integer> type = new HashMap<>();
        for (final Z d : parts) {
          final FactorSequence fs = Jaguar.factor(d);
          final List<Integer> exponents = new ArrayList<>();
          for (final Z q : fs.toZArray()) {
            exponents.add(fs.getExponent(q));
          }
          type.merge(exponents, 1, Integer::sum);
        }
        return types.add(type) ? Z.ONE : Z.ZERO;
      });
    });
  }
}
