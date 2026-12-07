package irvine.oeis.a125;

import irvine.math.game.ShortGame;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A125997 A106486-encodings of combinatorial games equivalent to game {0|1}.
 * @author Gregory Morse
 */
public class A125997 extends FilterSequence {

  /** Construct the sequence. */
  public A125997() {
    super(1, new A001477(), k -> ShortGame.equivalent(k, Z.valueOf(9)));
  }
}
