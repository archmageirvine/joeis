package irvine.oeis.a106;

import irvine.oeis.OptimalGolombRuler;

/**
 * A106677 Marks on lexicographically second 11-mark optimal Golomb ruler.
 * @author Georg Fischer, Gregory Morse
 */
public class A106677 extends OptimalGolombRuler {

  /** Construct the sequence. */
  public A106677() {
    super(0, 11, 2, 0, false);
  }
}
