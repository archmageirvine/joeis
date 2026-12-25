package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A256031 Number of irreducible idempotents in partial Brauer monoid PB_n.
 * @author Gregory Morse
 */
public class A256031 extends LambdaSequence {

  /** Construct the sequence. */
  public A256031() {
    super(1, n -> Z.valueOf(n).isOdd() ? Functions.FACTORIAL.z(n).multiply(2) : Z.valueOf(n).add(1).multiply(Functions.FACTORIAL.z(Z.valueOf(n).subtract(1))));
  }
}
