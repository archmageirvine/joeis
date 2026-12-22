package irvine.oeis.a210;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A210494 Biharmonic numbers: numbers m such that ( Hd(m)+Cd(m) )/2 is an integer, where Hd(m) and Cd(m) are the harmonic mean and the contraharmonic (or antiharmonic) mean of the divisors of m.
 * @author Gregory Morse
 */
public class A210494 extends FilterSequence {

  /** Construct the sequence. */
  public A210494() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      new Q(n.multiply(Functions.SIGMA.z(0, n)).add(Functions.SIGMA.z(2, n)), Functions.SIGMA.z(1, n)
        .multiply(2)).isInteger());
  }
}
