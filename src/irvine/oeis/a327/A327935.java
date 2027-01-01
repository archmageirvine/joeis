package irvine.oeis.a327;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A327935 Numbers for which the smallest prime factor of their arithmetic derivative is 5.
 * @author Gregory Morse
 */
public class A327935 extends FilterSequence {

  /** Construct the sequence. */
  public A327935() {
    super(1, new A000027(), n -> n.compareTo(Z.ONE) > 0 && Functions.LPF.z(Functions.ARD.z(n)).equals(Z.FIVE));
  }
}
