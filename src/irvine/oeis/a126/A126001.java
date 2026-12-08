package irvine.oeis.a126;

import irvine.math.game.ShortGame;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A126001 A106486-encodings of nonnegative combinatorial games, i.e., games whose value is &gt;= 0.
 * @author Gregory Morse
 */
public class A126001 extends FilterSequence {

  /** Construct the sequence. */
  public A126001() {
    super(1, new A001477(), k -> ShortGame.atLeast(k, Z.ZERO));
  }
}
