package irvine.oeis.a085;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000142;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A085692 Brocard's problem: squares which can be written as n!+1 for some n.
 * @author Georg Fischer
 */
public class A085692 extends FilterSequence {

  /** Construct the sequence. */
  public A085692() {
    super(1, new SimpleTransformSequence(new A000142(), k -> k.add(1)), SQUARE);
  }
}
