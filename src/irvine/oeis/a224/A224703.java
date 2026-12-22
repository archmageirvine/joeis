package irvine.oeis.a224;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A224703 Numbers divisible by the twice the number of their prime factors (counted with multiplicity), or numbers n divisible by 2*Omega(n).
 * @author Gregory Morse
 */
public class A224703 extends FilterSequence {

  /** Construct the sequence. */
  public A224703() {
    super(1, new LambdaSequence(2, Z::valueOf), n -> n.mod(Functions.BIG_OMEGA.z(n).multiply(2)).equals(Z.valueOf(0)));
  }
}
