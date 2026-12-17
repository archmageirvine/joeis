package irvine.oeis.a014;

import irvine.oeis.a000.A000290;
import irvine.oeis.games.SubtractionGame;

/**
 * A014586 Nim-Grundy function for Take-a-Square (or Subtract-a-Square) game.
 * @author Sean A. Irvine
 */
public class A014586 extends SubtractionGame {

  /** Construct the sequence. */
  public A014586() {
    super(new A000290());
  }
}
