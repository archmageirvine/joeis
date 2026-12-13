package irvine.oeis.a091;

import irvine.oeis.LambdaSequence;

/**
 * A091740 Third column (k=4) sequence of array A091534 ((5,2)-Stirling2).
 * @author Gregory Morse
 */
public class A091740 extends LambdaSequence {

  /** Construct the sequence. */
  public A091740() {
    this(new A091534());
  }

  private A091740(final A091534 table) {
    super(2, n -> table.a(n, 4));
  }
}
