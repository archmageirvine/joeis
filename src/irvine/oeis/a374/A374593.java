package irvine.oeis.a374;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A374593 Numbers k such that k - rad(k) + 1 is prime, where rad(k) is the radical A007947(k).
 * @author Gregory Morse
 */
public class A374593 extends FilterSequence {

  /** Construct the sequence. */
  public A374593() {
    super(1, new A000027(), n -> n.subtract(Functions.RAD.z(n)).add(1).isProbablePrime());
  }
}
