package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a248.A248218;

/**
 * A256346 Moduli n for which A248218(n) = 6.
 * @author Gregory Morse
 */
public class A256346 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A256346() {
    super(1, 1, new A248218(), Z.valueOf(6));
  }
}
