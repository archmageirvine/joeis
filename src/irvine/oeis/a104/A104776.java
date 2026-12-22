package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A104776 Numbers n such that n+2*prime(n) is a perfect square.
 * @author Gregory Morse
 */
public class A104776 extends FilterSequence {

  /** Construct the sequence. */
  public A104776() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.add(Functions.PRIME.z(n).multiply(2)).isSquare());
  }
}
