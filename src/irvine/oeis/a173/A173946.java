package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A173946 Numbers n such that omega(lambda(n)) = lambda(omega(n)).
 * @author Gregory Morse
 */
public class A173946 extends FilterSequence {

  /** Construct the sequence. */
  public A173946() {
    super(1, new A000027(), n -> n.isOne() || Functions.OMEGA.i(Functions.CARMICHAEL_LAMBDA.z(n)) == Functions.CARMICHAEL_LAMBDA.i(Functions.OMEGA.i(n)));
  }
}
