package irvine.oeis.a112;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A112393 Semiprimes n such that 3*n - 2 is a square.
 * @author Gregory Morse
 */
public class A112393 extends FilterSequence {

  /** Construct the sequence. */
  public A112393() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n).equals(Z.valueOf(2)) && n.multiply(3).subtract(2).isSquare());
  }
}
