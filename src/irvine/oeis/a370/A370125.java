package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a053.A053669;

/**
 * A370125 Numbers k such that the least prime dividing the arithmetic derivative of k is equal to the least prime not dividing k.
 * @author Gregory Morse
 */
public class A370125 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A370125() {
    super(1, 1, new A053669(), (k, p) -> k == 1 || Functions.LPF.z(Functions.ARD.z(k)).equals(p));
  }
}
