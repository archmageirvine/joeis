package irvine.oeis.a367;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A367496 Semiprimes k such that 2*k - 1 and 2*k + 1 are also semiprimes.
 * @author Gregory Morse
 */
public class A367496 extends FilterSequence {

  /** Construct the sequence. */
  public A367496() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n).equals(Z.valueOf(2)) && Functions.BIG_OMEGA.z(n.multiply(2)
        .subtract(1)).equals(Z.valueOf(2)) && Functions.BIG_OMEGA.z(n.multiply(2)
        .add(1)).equals(Z.valueOf(2)));
  }
}
