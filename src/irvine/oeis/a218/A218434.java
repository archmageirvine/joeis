package irvine.oeis.a218;

import irvine.oeis.LambdaSequence;
import irvine.oeis.TableauShapeMoments;

/**
 * A218434 Sum of the 7th powers of the numbers of standard Young tableaux over all partitions of n.
 * @author Gregory Morse
 */
public class A218434 extends LambdaSequence {

  /** Construct the sequence. */
  public A218434() {
    super(0, n -> TableauShapeMoments.a(Math.toIntExact(n), 7));
  }
}
