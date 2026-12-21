package irvine.oeis.a318;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a182.A182222;

/**
 * A318289 Number of standard Young tableaux of 2n cells and height &gt;= n.
 * @author Gregory Morse
 */
public class A318289 extends LambdaSequence {

  private A318289(final A182222 table) {
    super(0, n -> table.a(2 * n, n));
  }

  /** Construct the sequence. */
  public A318289() {
    this(new A182222());
  }
}
