package irvine.oeis.a374;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A374532 Number of complete unit squares that fit inside a circle of radius sqrt(n^2+1) centered at the origin of a square lattice.
 * @author Gregory Morse
 */
public class A374532 extends LambdaSequence {

  /** Construct the sequence. */
  public A374532() {
    super(0, n ->
      Integers.SINGLETON.sum(0, Z.valueOf(n).subtract(1).longValueExact(),
        i -> Functions.SQRT.z(Z.ONE.shiftLeft(1).multiply(n).subtract(i).multiply(i).add(1)))
        .multiply(Z.ONE.shiftLeft(2)));
  }
}
