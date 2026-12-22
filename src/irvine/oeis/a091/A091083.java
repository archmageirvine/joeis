package irvine.oeis.a091;

import irvine.oeis.ReversalMultiples;

/**
 * A091083 Numbers k which when converted to base 9, reversed and converted back to base 10 yield a number m such that k mod m = 0. Cases which are trivial or result in digit loss are excluded.
 * @author Gregory Morse
 */
public class A091083 extends ReversalMultiples {

  /** Construct the sequence. */
  public A091083() {
    super(9);
  }
}
