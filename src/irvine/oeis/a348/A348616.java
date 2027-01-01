package irvine.oeis.a348;

import irvine.oeis.Combiner;
import irvine.oeis.a074.A074206;

/**
 * A348616 Number of ordered factorizations of n with adjacent equal factors.
 * @author Gregory Morse
 */
public class A348616 extends Combiner {

  /** Construct the sequence. */
  public A348616() {
    super(1, new A074206().skip(), new A348611(), SUBTRACT);
  }
}
