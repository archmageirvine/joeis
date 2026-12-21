package irvine.oeis.a097;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A097822 Numbers n such that n^2+n+41 (Euler's "prime generating polynomial") has more than 2 prime factors.
 * @author Gregory Morse
 */
public class A097822 extends FilterSequence {

  /** Construct the sequence. */
  public A097822() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.BIG_OMEGA.z(n.pow(2).add(n).add(41)).compareTo(Z.valueOf(2)) > 0);
  }
}
