package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A256798 Numbers whose minimal alternating squares representation has trace 2 or -2.
 * @author Gregory Morse
 */
public class A256798 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A256798() {
    super(1, 0, new A256791(), t -> t.abs().equals(Z.TWO));
  }
}
