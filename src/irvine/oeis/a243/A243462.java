package irvine.oeis.a243;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A243462 Numbers n such that prime(n) and phi(n) have the same decimal digits.
 * @author Gregory Morse
 */
public class A243462 extends FilterSequence {

  /** Construct the sequence. */
  public A243462() {
    super(1, new A000027(), n -> Functions.SYNDROME.i(Functions.PRIME.z(n)) == Functions.SYNDROME.i(Functions.PHI.z(n)));
  }
}
