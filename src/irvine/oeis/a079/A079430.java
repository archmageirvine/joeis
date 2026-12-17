package irvine.oeis.a079;

import irvine.oeis.OptimalGolombRuler;

/**
 * A079430 Marks on lexicographically earliest 11-mark optimal Golomb ruler.
 * @author Georg Fischer, Gregory Morse
 */
public class A079430 extends OptimalGolombRuler {

  /** Construct the sequence. */
  public A079430() {
    super(1, 11, 1, 0, false);
  }
}
