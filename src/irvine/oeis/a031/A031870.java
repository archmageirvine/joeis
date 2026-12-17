package irvine.oeis.a031;

import irvine.oeis.OptimalGolombRuler;

/**
 * A031870 Lexically first 7-mark Golomb ruler.
 * @author Georg Fischer, Gregory Morse
 */
public class A031870 extends OptimalGolombRuler {

  /** Construct the sequence. */
  public A031870() {
    super(1, 7, 1, 1, false);
  }
}
