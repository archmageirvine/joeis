package irvine.oeis.a293;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a182.A182172;

/**
 * A293128 Number of standard Young tableaux of 2n cells and height &lt;= n.
 * @author Gregory Morse
 */
public class A293128 extends LambdaSequence {

  private A293128(final A182172 table) {
    super(0, n -> table.matrixElement(Math.toIntExact(2 * n), Math.toIntExact(n)));
  }

  /** Construct the sequence. */
  public A293128() {
    this(new A182172());
  }
}
