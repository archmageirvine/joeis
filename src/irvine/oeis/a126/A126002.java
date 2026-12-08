package irvine.oeis.a126;

import irvine.math.game.ShortGame;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A126002 A106486-encodings of combinatorial games whose value is &lt;= 0.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A126002 extends FilterSequence {

  /** Construct the sequence. */
  public A126002() {
    super(1, new A001477(), k -> ShortGame.atLeast(Z.ZERO, k));
  }
}
