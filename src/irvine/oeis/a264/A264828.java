package irvine.oeis.a264;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A264828 Nonprimes that are not twice a prime.
 * @author Gregory Morse
 */
public class A264828 extends FilterSequence {

  /** Construct the sequence. */
  public A264828() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (!n.isProbablePrime()) && (!Functions.BIG_OMEGA.z(n).equals(Z.valueOf(2)) || n.isOdd()));
  }
}
