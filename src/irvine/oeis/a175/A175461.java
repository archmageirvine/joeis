package irvine.oeis.a175;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A175461 Semiprimes of form 8n+5.
 * @author Gregory Morse
 */
public class A175461 extends FilterSequence {

  /** Construct the sequence. */
  public A175461() {
    super(1, new A001358(), n -> n.mod(8) == 5);
  }
}
