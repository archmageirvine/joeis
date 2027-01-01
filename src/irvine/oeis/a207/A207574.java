package irvine.oeis.a207;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A207574 Numbers k such that phi(k)+2 divides k+2.
 * @author Gregory Morse
 */
public class A207574 extends FilterSequence {

  /** Construct the sequence. */
  public A207574() {
    super(1, new A000027(), k -> k.add(2).mod(Functions.PHI.z(k).add(2)).isZero());
  }
}
