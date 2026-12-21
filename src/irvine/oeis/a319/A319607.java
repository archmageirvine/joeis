package irvine.oeis.a319;

import irvine.oeis.LambdaSequence;
import irvine.oeis.TableauShapeMoments;

/**
 * A319607 Sum of the n-th powers of the numbers of standard Young tableaux over all partitions of n.
 * @author Gregory Morse
 */
public class A319607 extends LambdaSequence {

  /** Construct the sequence. */
  public A319607() {
    super(0, n -> TableauShapeMoments.a(Math.toIntExact(n), Math.toIntExact(n)));
  }
}
