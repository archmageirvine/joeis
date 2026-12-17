package irvine.oeis.a079;

import irvine.oeis.OptimalGolombRuler;

/**
 * A079426 Marks on lexicographically earliest 10-mark optimal Golomb ruler.
 * @author Georg Fischer, Gregory Morse
 */
public class A079426 extends OptimalGolombRuler {

  /** Construct the sequence. */
  public A079426() {
    super(1, 10, 1, 0, false);
  }
}
