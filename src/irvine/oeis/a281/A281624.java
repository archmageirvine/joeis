package irvine.oeis.a281;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A281624 Numbers m such that 2^phi(m) + 1 is prime (Fermat prime).
 * @author Gregory Morse
 */
public class A281624 extends FilterSequence {

  /** Construct the sequence. */
  public A281624() {
    super(1, new A000027(), k -> Z.TWO.pow(Functions.PHI.z(k)).add(1).isProbablePrime());
  }
}
