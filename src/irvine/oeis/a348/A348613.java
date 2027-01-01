package irvine.oeis.a348;

import irvine.oeis.Combiner;
import irvine.oeis.a074.A074206;

/**
 * A348613 Number of non-alternating ordered factorizations of n.
 * @author Gregory Morse
 */
public class A348613 extends Combiner {

  /** Construct the sequence. */
  public A348613() {
    super(1, new A074206().skip(), new A348610(), SUBTRACT);
  }
}
