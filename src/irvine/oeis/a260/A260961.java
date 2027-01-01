package irvine.oeis.a260;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A260961 Numbers n such that phi(n') = phi(n)', where phi(n) is the Euler totient function of n and n' is the arithmetic derivative of n.
 * @author Gregory Morse
 */
public class A260961 extends FilterSequence {

  /** Construct the sequence. */
  public A260961() {
    super(1, new A000027(), n -> Functions.PHI.z(Functions.ARD.z(n)).equals(Functions.ARD.z(Functions.PHI.z(n))));
  }
}
