package irvine.oeis.a031;

import irvine.oeis.OptimalGolombRuler;

/**
 * A031871 Lexically first 8-mark Golomb ruler.
 * @author Georg Fischer, Gregory Morse
 */
public class A031871 extends OptimalGolombRuler {

  /** Construct the sequence. */
  public A031871() {
    super(1, 8, 1, 1, false);
  }
}
