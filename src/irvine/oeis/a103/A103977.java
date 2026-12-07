package irvine.oeis.a103;

import irvine.factor.util.DivisorSubsetSums;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A103977 Zumkeller deficiency of n: Let d_1 ... d_k be the divisors of n. Then a(n) = min_{ e_1 = +-1, ... e_k = +-1 } | Sum_i e_i d_i |.
 * +-1 } | Sum_i e_i d_i |.
 * @author Gregory Morse
 */
public class A103977 extends LambdaSequence {

  /** Construct the sequence. */
  public A103977() {
    super(1, n -> DivisorSubsetSums.deficiency(Z.valueOf(n)));
  }
}
