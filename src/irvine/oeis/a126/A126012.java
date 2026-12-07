package irvine.oeis.a126;

import irvine.math.game.ShortGame;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A126012 A106486-encoding of the canonical representative of the combinatorial game with code n.
 * @author Gregory Morse
 */
public class A126012 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A126012() {
    super(0, new A001477(), ShortGame::canonical);
  }
}
