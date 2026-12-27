package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A193330 Number of prime factors of n^2 + 1, counted with multiplicity.
 * @author Gregory Morse
 */
public class A193330 extends LambdaSequence {

  /** Construct the sequence. */
  public A193330() {
    super(0, n -> Functions.BIG_OMEGA.z(Z.valueOf(n).square().add(1)));
  }
}
