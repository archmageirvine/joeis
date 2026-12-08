package irvine.oeis.a106;

import irvine.math.game.ShortGame;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A106485 CGT-tree negating involution of nonnegative integers.
 * @author Gregory Morse
 */
public class A106485 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A106485() {
    super(0, new A001477(), ShortGame::negate);
  }
}
