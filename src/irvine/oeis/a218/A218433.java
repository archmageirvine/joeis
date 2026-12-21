package irvine.oeis.a218;

import irvine.oeis.LambdaSequence;
import irvine.oeis.TableauShapeMoments;

/**
 * A218433 Sum of the 6th powers of the numbers of standard Young tableaux over all partitions of n.
 * @author Gregory Morse
 */
public class A218433 extends LambdaSequence {

  /** Construct the sequence. */
  public A218433() {
    super(0, n -> TableauShapeMoments.a(Math.toIntExact(n), 6));
  }
}
