package irvine.oeis.a263;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A263580 Numbers n such that n and Fibonacci(n) have at least one common digit.
 * @author Gregory Morse
 */
public class A263580 extends FilterSequence {

  /** Construct the sequence. */
  public A263580() {
    super(0, new A001477(), n -> Functions.SYNDROME.z(n).and(Functions.SYNDROME.z(Functions.FIBONACCI.z(n))).signum() != 0);
  }
}
