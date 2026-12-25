package irvine.oeis.a162;

import irvine.oeis.UnionSequence;
import irvine.oeis.a000.A000079;

/**
 * A162724 Binary Keith numbers.
 * @author Gregory Morse
 */
public class A162724 extends UnionSequence {

  /** Construct the sequence. */
  public A162724() {
    super(new A162363(), new A000079());
  }
}
