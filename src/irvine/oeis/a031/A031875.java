package irvine.oeis.a031;

import irvine.oeis.OptimalGolombRuler;

/**
 * A031875 Lexically first 12-mark Golomb ruler.
 * @author Georg Fischer, Gregory Morse
 */
public class A031875 extends OptimalGolombRuler {

  /** Construct the sequence. */
  public A031875() {
    super(1, 12, 1, 1, false);
  }
}
