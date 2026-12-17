package irvine.oeis.a079;

import irvine.oeis.OptimalGolombRuler;

/**
 * A079287 Marks on lexicographically earliest 7-mark optimal Golomb ruler.
 * @author Georg Fischer, Gregory Morse
 */
public class A079287 extends OptimalGolombRuler {

  /** Construct the sequence. */
  public A079287() {
    super(1, 7, 1, 0, false);
  }
}
