package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a248.A248218;

/**
 * A256349 Moduli n for which A248218(n) = 9.
 * @author Gregory Morse
 */
public class A256349 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A256349() {
    super(1, 1, new A248218(), Z.valueOf(9));
  }
}
