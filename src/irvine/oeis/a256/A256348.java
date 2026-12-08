package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a248.A248218;

/**
 * A256348 Moduli n for which A248218(n) = 8.
 * @author Gregory Morse
 */
public class A256348 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A256348() {
    super(1, 1, new A248218(), Z.valueOf(8));
  }
}
