package irvine.oeis.a102;

import irvine.oeis.Combiner;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a000.A000045;

/**
 * A102867 Prime differences between k-th prime and k-th Fibonacci number.
 * @author Gregory Morse
 */
public class A102867 extends FilterSequence {

  /** Construct the sequence. */
  public A102867() {
    super(1, new Combiner(new A000045().skip(1), new A000040(), Combiner.SUBTRACT), v -> v.abs().isProbablePrime());
  }
}
