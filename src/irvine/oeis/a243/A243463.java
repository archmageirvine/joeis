package irvine.oeis.a243;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A243463 Numbers n such that prime(n) and phi(n) have no common digits.
 * @author Gregory Morse
 */
public class A243463 extends FilterSequence {

  /** Construct the sequence. */
  public A243463() {
    super(1, new A000027(), n -> (Functions.SYNDROME.i(Functions.PRIME.z(n)) & Functions.SYNDROME.i(Functions.PHI.z(n))) == 0);
  }
}
