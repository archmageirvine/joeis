package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A217837 Numbers n such that 4n - 1 and 4n + 1 are both semiprimes.
 * @author Gregory Morse
 */
public class A217837 extends FilterSequence {

  /** Construct the sequence. */
  public A217837() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n.multiply(4).subtract(1)).equals(Z.valueOf(2)) && Functions.BIG_OMEGA.z(n
        .multiply(4).add(1)).equals(Z.valueOf(2)));
  }
}
