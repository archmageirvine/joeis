package irvine.oeis.a171;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A171995 Twin natural nonprimes with nonprime number of prime factors.
 * @author Gregory Morse
 */
public class A171995 extends FilterSequence {

  /** Construct the sequence. */
  public A171995() {
    super(1, new A000027(), n -> !n.isProbablePrime() && !Functions.BIG_OMEGA.z(n).isProbablePrime() && ((n.mod(6) == 1 && !n.subtract(2).isProbablePrime()) || (n.mod(6) == 5 && !n.add(2).isProbablePrime())));
  }
}
