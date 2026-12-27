package irvine.oeis.a222;

import irvine.oeis.LambdaSequence;

/**
 * A222187 Number of toroidal n X 2 binary arrays, allowing rotation and/or reflection of the rows and/or the columns.
 * @author Gregory Morse
 */
public class A222187 extends LambdaSequence {

  /** Construct the sequence. */
  public A222187() {
    super(1, n -> A222188.count(Math.toIntExact(n), 2));
  }
}
