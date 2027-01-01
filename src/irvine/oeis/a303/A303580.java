package irvine.oeis.a303;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A303580 List of starts of nondecreasing runs of values of the Euler totient function phi(n) (A000010(n)).
 * @author Gregory Morse
 */
public class A303580 extends FilterSequence {

  /** Construct the sequence. */
  public A303580() {
    super(1, new A000027(), n -> n.isOne() || Functions.PHI.z(n).compareTo(Functions.PHI.z(n.subtract(1))) < 0);
  }
}
