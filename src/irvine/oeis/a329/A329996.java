package irvine.oeis.a329;

import irvine.oeis.cons.BeattySequence;

/**
 * A329996 Beatty sequence for x^3, where 1/x^3 + 1/3^x = 1.
 * @author Gregory Morse
 */
public class A329996 extends BeattySequence {

  /** Construct the sequence. */
  public A329996() {
    super(1, new A329995().getCR().pow(3));
  }
}
