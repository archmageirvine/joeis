package irvine.oeis.a031;

import irvine.oeis.OptimalGolombRuler;

/**
 * A031874 Lexically first 11-mark Golomb ruler.
 * @author Georg Fischer, Gregory Morse
 */
public class A031874 extends OptimalGolombRuler {

  /** Construct the sequence. */
  public A031874() {
    super(1, 11, 1, 1, false);
  }
}
