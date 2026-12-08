package irvine.oeis.a126;

import irvine.math.game.ShortGame;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A126005 A106486-encodings of combinatorial games whose value is less than zero.
 * @author Gregory Morse
 */
public class A126005 extends FilterSequence {

  /** Construct the sequence. */
  public A126005() {
    super(1, new A001477(), k -> !ShortGame.atLeast(k, Z.ZERO) && ShortGame.atLeast(Z.ZERO, k));
  }
}
