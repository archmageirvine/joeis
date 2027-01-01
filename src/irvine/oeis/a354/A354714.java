package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A354714 Nonprime numbers k such that the number of divisors of k divides k+1.
 * @author Gregory Morse
 */
public class A354714 extends FilterSequence {

  /** Construct the sequence. */
  public A354714() {
    super(1, new A000027(), k -> !k.isProbablePrime() && k.add(1).mod(Functions.SIGMA0.z(k)).isZero());
  }
}
