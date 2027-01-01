package irvine.oeis.a326;

import irvine.oeis.Combiner;
import irvine.oeis.a066.A066186;

/**
 * A326982 Total sum of composite parts in all partitions of n.
 * @author Gregory Morse
 */
public class A326982 extends Combiner {

  /** Construct the sequence. */
  public A326982() {
    super(0, new A066186(), new A326958(), SUBTRACT);
  }
}
