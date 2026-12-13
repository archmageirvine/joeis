package irvine.oeis.a325;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A325570
 * @author Gregory Morse
 */
public class A325570 extends FilterSequence {

  /** Construct the sequence. */
  public A325570() {
    super(1, new A000027(), n -> A325566.largest(n, false).isOne());
  }
}
