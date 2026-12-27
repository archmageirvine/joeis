package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A319141 Prime numbers p such that p squared + p reversed is also prime.
 * @author Gregory Morse
 */
public class A319141 extends FilterSequence {

  /** Construct the sequence. */
  public A319141() {
    super(1, new A000040(), n -> n.square().add(Functions.REVERSE.z(10, n)).isProbablePrime());
  }
}
