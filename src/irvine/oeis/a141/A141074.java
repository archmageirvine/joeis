package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A141074 a(n) = n^(n+1)-(n+1)^n+1-(-1)^prime(n+1)-(-1)^(n+1).
 * @author Gregory Morse
 */
public class A141074 extends LambdaSequence {

  /** Construct the sequence. */
  public A141074() {
    super(0, n ->
      Z.valueOf(n).pow(Z.valueOf(n).add(1)).subtract(Z.valueOf(n).add(1).pow(n)).add(1)
        .subtract(Z.valueOf(-1).pow(Functions.PRIME.z(Z.valueOf(n).add(1)))).subtract(Z.valueOf(-1)
        .pow(Z.valueOf(n).add(1))));
  }
}
