package irvine.oeis.a112;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A112666 Semiprimes n such that 3*n + 4 is a square.
 * @author Gregory Morse
 */
public class A112666 extends FilterSequence {

  /** Construct the sequence. */
  public A112666() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.BIG_OMEGA.z(n).equals(Z.valueOf(2)) && n.multiply(3).add(4).isSquare());
  }
}
