package irvine.oeis.a222;

import irvine.oeis.LambdaSequence;

/**
 * A222190 Number of toroidal n X 4 binary arrays, allowing rotation and/or reflection of the rows and/or the columns.
 * @author Gregory Morse
 */
public class A222190 extends LambdaSequence {

  /** Construct the sequence. */
  public A222190() {
    super(1, n -> A222188.count(Math.toIntExact(n), 4));
  }
}
