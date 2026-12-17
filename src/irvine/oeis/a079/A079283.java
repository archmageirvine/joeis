package irvine.oeis.a079;

import irvine.oeis.OptimalGolombRuler;

/**
 * A079283 Marks on lexicographically earliest 6-mark optimal Golomb ruler.
 * @author Georg Fischer, Gregory Morse
 */
public class A079283 extends OptimalGolombRuler {

  /** Construct the sequence. */
  public A079283() {
    super(1, 6, 1, 0, false);
  }
}
