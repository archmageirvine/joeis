package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A116021 phi(n) plus the n-th prime gives a square.
 * @author Gregory Morse
 */
public class A116021 extends FilterSequence {

  /** Construct the sequence. */
  public A116021() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PHI.z(n).add(Functions.PRIME.z(n)).isSquare());
  }
}
