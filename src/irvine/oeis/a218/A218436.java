package irvine.oeis.a218;

import irvine.oeis.LambdaSequence;
import irvine.oeis.TableauShapeMoments;

/**
 * A218436 Sum of the 9th powers of the numbers of standard Young tableaux over all partitions of n.
 * @author Gregory Morse
 */
public class A218436 extends LambdaSequence {

  /** Construct the sequence. */
  public A218436() {
    super(0, n -> TableauShapeMoments.a(Math.toIntExact(n), 9));
  }
}
