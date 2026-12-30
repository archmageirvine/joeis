package irvine.oeis.a325;

import irvine.oeis.DirectSequence;
import irvine.oeis.MultiplicativeSequence;
import irvine.oeis.a126.A126796;

/**
 * A325988 Number of covering (or complete) factorizations of n.
 * @author Gregory Morse
 */
public class A325988 extends MultiplicativeSequence {

  private A325988(final DirectSequence partitions) {
    super(1, (p, e) -> partitions.a(e));
  }

  /** Construct the sequence. */
  public A325988() {
    this(DirectSequence.create(new A126796()));
  }
}
