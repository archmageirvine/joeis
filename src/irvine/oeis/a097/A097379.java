package irvine.oeis.a097;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A097379 Numbers m such that 1+SquareFreeKernel(m) is prime.
 * @author Gregory Morse
 */
public class A097379 extends FilterSequence {

  /** Construct the sequence. */
  public A097379() {
    super(1, new A000027(), n -> Functions.RAD.z(n).add(1).isProbablePrime());
  }
}
