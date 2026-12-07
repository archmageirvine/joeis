package irvine.oeis.a321;

import irvine.oeis.LambdaSequence;

/**
 * A321880 Number of partitions of n into colored blocks of equal parts with colors from a set of size n.
 * @author Gregory Morse
 */
public class A321880 extends LambdaSequence {

  /** Construct the sequence. */
  public A321880() {
    this(new A321878());
  }

  private A321880(final A321878 table) {
    super(0, n -> table.labeled(n.intValue(), n));
  }
}
