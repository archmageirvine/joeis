package irvine.oeis.a175;

import irvine.oeis.Combiner;

/**
 * A175947 A175945(n)-A175946(n).
 * @author Gregory Morse
 */
public class A175947 extends Combiner {

  /** Construct the sequence. */
  public A175947() {
    super(1, new A175945(), new A175946(), SUBTRACT);
  }
}
