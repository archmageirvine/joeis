package irvine.oeis.a014;

import irvine.oeis.a000.A000142;
import irvine.oeis.games.SubtractionGame;

/**
 * A014587 Nim function for Take-a-Factorial-Game (a subtraction game).
 * @author Sean A. Irvine
 */
public class A014587 extends SubtractionGame {

  /** Construct the sequence. */
  public A014587() {
    super(new A000142());
  }
}
